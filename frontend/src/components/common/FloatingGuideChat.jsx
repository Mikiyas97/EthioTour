import { useState, useEffect, useRef } from 'react';
import { Link } from 'react-router-dom';
import { Send, Square, RotateCcw, X } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { api } from '../../services/api';
import { resolveImageUrl } from '../../services/mappers';
import { validateText } from '../../services/validation';
import ChatMarkdown from './ChatMarkdown';

const CHATBOT_LOGO_URL = resolveImageUrl('/uploads/images/ethiotourai.svg');

const STORAGE_KEY = 'ethiotour_guide_chat_history';
const MAX_STORED_MESSAGES = 50;
const MAX_HISTORY_TURNS = 12;

const PROMPT_CHIPS = [
  'Best season to visit Ethiopia?',
  'How does Ethiopian Local Time work?',
  'Tell me about Lalibela',
  'Safety tips for Danakil Depression',
  'Recommend a tour package',
  'Cultural etiquette at sacred sites',
];

function createWelcomeMessage(destinationCount) {
  return {
    id: 'msg-welcome',
    role: 'assistant',
    text: `Selam! I am Guzo, your Ethiopia Travel Guide companion. Ask me about our ${destinationCount || 'featured'} destinations, Ethiopian Local Time, best travel seasons, or curated tour routes.`,
    links: [{ label: 'Explore Destinations', to: '/destinations' }],
  };
}

function readStoredMessages(welcomeMsg) {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (!raw) return [welcomeMsg];
    const parsed = JSON.parse(raw);
    if (!Array.isArray(parsed) || parsed.length === 0) return [welcomeMsg];
    const valid = parsed
      .filter((m) => m && typeof m.id === 'string' && (m.role === 'user' || m.role === 'assistant') && typeof m.text === 'string')
      .map((m) => (m.id === 'msg-welcome' ? welcomeMsg : m));
    return valid.length > 0 ? valid.slice(-MAX_STORED_MESSAGES) : [welcomeMsg];
  } catch {
    return [welcomeMsg];
  }
}

function writeStoredMessages(messages) {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(messages.slice(-MAX_STORED_MESSAGES)));
  } catch {
    // Ignore storage quota or private-browsing errors
  }
}

export default function FloatingGuideChat() {
  const { destinations } = useAppData();
  const welcomeMsg = createWelcomeMessage(destinations.length);

  const [isOpen, setIsOpen] = useState(false);
  const [messages, setMessages] = useState(() => readStoredMessages(welcomeMsg));
  const [input, setInput] = useState('');
  const [phase, setPhase] = useState('idle'); // idle | thinking | speaking
  const [streamingText, setStreamingText] = useState('');
  const [pendingReply, setPendingReply] = useState(null);
  const [inputError, setInputError] = useState('');

  const streamRef = useRef(null);
  const streamContainerRef = useRef(null);

  useEffect(() => {
    const toPersist = pendingReply
      ? [...messages, { id: 'a-pending', role: 'assistant', text: pendingReply.text, links: pendingReply.links }]
      : messages;
    writeStoredMessages(toPersist);
  }, [messages, pendingReply]);

  useEffect(() => {
    if (isOpen && streamContainerRef.current) {
      streamContainerRef.current.scrollTop = streamContainerRef.current.scrollHeight;
    }
  }, [isOpen, messages, streamingText, phase]);

  useEffect(() => {
    const openHandler = () => setIsOpen(true);
    window.addEventListener('ethiotour:open-guide-chat', openHandler);
    return () => {
      window.removeEventListener('ethiotour:open-guide-chat', openHandler);
      if (streamRef.current) clearInterval(streamRef.current);
    };
  }, []);

  const stopTimers = () => {
    if (streamRef.current) {
      clearInterval(streamRef.current);
      streamRef.current = null;
    }
  };

  const commitAssistantReply = (reply) => {
    setMessages((prev) => [
      ...prev,
      { id: `a-${Date.now()}`, role: 'assistant', text: reply.text, links: reply.links },
    ]);
  };

  const finishImmediate = () => {
    stopTimers();
    if (pendingReply) {
      commitAssistantReply(pendingReply);
      setPendingReply(null);
    }
    setStreamingText('');
    setPhase('idle');
  };

  const askQuestion = async (questionText) => {
    const trimmed = questionText.trim();
    if (phase !== 'idle') return;
    const validationError = validateText(trimmed, 'Question', { max: 1000 });
    if (validationError) {
      setInputError(validationError);
      return;
    }
    setInputError('');

    const history = messages
      .filter((m) => m.id !== 'msg-welcome' && !m.isError && m.text.trim())
      .slice(-MAX_HISTORY_TURNS)
      .map((m) => ({
        role: m.role,
        text: m.text.slice(0, 2000),
      }));

    const userMsg = { id: `u-${Date.now()}`, role: 'user', text: trimmed };
    setMessages((prev) => [...prev, userMsg]);
    setInput('');
    setStreamingText('');
    setPhase('thinking');

    try {
      const res = await api.post(
        '/api/v1/travel-guide/ask',
        { question: trimmed, history },
        { auth: false }
      );
      const reply = {
        text: res?.answer || 'I could not find an answer right now. Please try rephrasing your question.',
        links: [],
      };
      // Persist immediately in case user closes or navigates mid-animation
      setPendingReply(reply);
      setPhase('speaking');

      const words = reply.text.split(/(\s+)/);
      let cursor = 0;

      streamRef.current = setInterval(() => {
        cursor += 2;
        if (cursor >= words.length) {
          stopTimers();
          commitAssistantReply(reply);
          setPendingReply(null);
          setStreamingText('');
          setPhase('idle');
        } else {
          setStreamingText(words.slice(0, cursor).join(''));
        }
      }, 24);
    } catch (err) {
      setMessages((prev) => [
        ...prev,
        {
          id: `err-${Date.now()}`,
          role: 'assistant',
          isError: true,
          text: err.message || 'Unable to reach the travel guide assistant right now.',
        },
      ]);
      setPhase('idle');
    }
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    askQuestion(input);
  };

  const handleResetChat = () => {
    stopTimers();
    const fresh = [createWelcomeMessage(destinations.length)];
    setMessages(fresh);
    writeStoredMessages(fresh);
    setStreamingText('');
    setPendingReply(null);
    setPhase('idle');
  };

  return (
    <>
      {!isOpen && (
        <button
          type="button"
          onClick={() => setIsOpen(true)}
          className="et-guide-fab"
          aria-label="Open Guzo AI Travel Guide"
          title="Ask Guzo AI"
        >
          <img
            src={CHATBOT_LOGO_URL}
            alt="Guzo AI Travel Guide"
            className="et-guide-fab-img"
          />
        </button>
      )}

      {isOpen && (
        <section
          className="et-guide-floating-panel et-card"
          aria-label="Guzo AI Travel Guide Chat"
        >
          <div
            className="p-3 border-bottom d-flex align-items-center justify-content-between gap-2 flex-shrink-0"
            style={{ backgroundColor: 'var(--et-surface-subtle)' }}
          >
            <div className="d-flex align-items-center gap-2 min-width-0">
              <div
                className={`et-guide-avatar-wrap et-guide-avatar-wrap-sm ${phase === 'speaking' ? 'is-speaking' : phase === 'thinking' ? 'is-thinking' : ''
                  }`}
              >
                <div className="et-guide-avatar-ring" />
                <div className="et-guide-avatar et-guide-avatar-logo">
                  <img src={CHATBOT_LOGO_URL} alt="Guzo AI" className="et-guide-avatar-img" />
                </div>
              </div>
              <div className="min-width-0">
                <div className="d-flex align-items-center gap-2">
                  <h2 className="font-display fw-bold h6 mb-0">Guzo</h2>
                </div>
                <div className="text-muted text-truncate" style={{ fontSize: '0.72rem' }}>
                  {phase === 'thinking'
                    ? 'Checking destination & season notes...'
                    : phase === 'speaking'
                      ? 'Answering...'
                      : ''}
                </div>
              </div>
            </div>

            <div className="d-flex align-items-center gap-1 flex-shrink-0">
              <button
                type="button"
                onClick={handleResetChat}
                className="et-icon-btn"
                title="Clear chat history"
                aria-label="Clear chat history"
              >
                <RotateCcw size={15} />
              </button>
              <button
                type="button"
                onClick={() => setIsOpen(false)}
                className="et-icon-btn"
                title="Minimize chat"
                aria-label="Minimize chat"
              >
                <X size={16} />
              </button>
            </div>
          </div>

          <div ref={streamContainerRef} className="et-chat-stream et-guide-floating-stream flex-grow-1">
            {messages.map((msg) => (
              <div
                key={msg.id}
                className={`d-flex flex-column et-msg-enter ${msg.role === 'user' ? 'align-items-end' : 'align-items-start'}`}
              >
                <div
                  className={msg.role === 'user' ? 'et-msg-bubble-user small' : 'et-msg-bubble-bot small text-dark'}
                  style={msg.role === 'user' ? { whiteSpace: 'pre-line' } : undefined}
                >
                  {msg.role === 'assistant' ? <ChatMarkdown text={msg.text} /> : msg.text}
                </div>
                {msg.links && msg.links.length > 0 && (
                  <div className="d-flex flex-wrap gap-1 mt-2">
                    {msg.links.map((lk) => (
                      <Link
                        key={lk.to + lk.label}
                        to={lk.to}
                        onClick={() => setIsOpen(false)}
                        className="btn btn-outline-ink btn-sm py-1 px-2"
                        style={{ fontSize: '0.74rem' }}
                      >
                        {lk.label} →
                      </Link>
                    ))}
                  </div>
                )}
              </div>
            ))}

            {phase === 'thinking' && (
              <div className="d-flex align-items-start et-msg-enter">
                <div className="et-msg-bubble-bot">
                  <div className="et-wave-dots" aria-label="Guzo is thinking">
                    <span />
                    <span />
                    <span />
                  </div>
                </div>
              </div>
            )}

            {phase === 'speaking' && (
              <div className="d-flex align-items-start et-msg-enter">
                <div className="et-msg-bubble-bot small text-dark">
                  <ChatMarkdown text={streamingText} suffix={<span className="et-typing-caret" />} />
                </div>
              </div>
            )}
          </div>

          <div className="px-3 py-2 border-top flex-shrink-0" style={{ backgroundColor: 'var(--et-surface-subtle)' }}>
            <div className="et-pills-scroll">
              {PROMPT_CHIPS.map((prompt) => (
                <button
                  key={prompt}
                  type="button"
                  disabled={phase !== 'idle'}
                  onClick={() => askQuestion(prompt)}
                  className="et-filter-pill"
                  style={{ fontSize: '0.74rem', padding: '0.28rem 0.65rem' }}
                >
                  {prompt}
                </button>
              ))}
            </div>
          </div>

          <form onSubmit={handleSubmit} noValidate className="p-2 p-sm-3 border-top bg-white flex-shrink-0">
            {inputError && <div className="text-danger small mb-1">{inputError}</div>}
            <div className="d-flex gap-2">
              <input
                type="text"
                className="form-control form-control-sm"
                placeholder="Ask about Lalibela, seasons, tours..."
                value={input}
                maxLength={1000}
                onChange={(e) => {
                  setInput(e.target.value);
                  if (inputError) setInputError('');
                }}
                disabled={phase !== 'idle'}
              />
              {phase === 'idle' ? (
                <button
                  type="submit"
                  className="btn btn-forest btn-sm px-3 d-inline-flex align-items-center gap-1 flex-shrink-0"
                  disabled={!input.trim()}
                >
                  <Send size={14} /> Ask
                </button>
              ) : (
                <button
                  type="button"
                  onClick={finishImmediate}
                  className="btn btn-outline-ink btn-sm px-3 d-inline-flex align-items-center gap-1 flex-shrink-0"
                >
                  <Square size={13} /> Stop
                </button>
              )}
            </div>
          </form>
        </section>
      )}
    </>
  );
}
