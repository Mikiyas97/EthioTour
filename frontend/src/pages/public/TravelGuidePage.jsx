import { useState, useEffect, useRef } from 'react';
import { Link } from 'react-router-dom';
import { Calendar, Clock, Car, ShieldCheck, Compass, Send, Sparkles, Square, RotateCcw } from 'lucide-react';
import { useAppData } from '../../context/AppDataContext';
import { api } from '../../services/api';

const ICONS = {
  seasons: Calendar,
  'time-calendar': Clock,
  transport: Car,
  'culture-etiquette': ShieldCheck,
};

const PROMPT_CHIPS = [
  'Best season to visit Ethiopia?',
  'How does Ethiopian Local Time work?',
  'Tell me about Lalibela',
  'Safety tips for Danakil Depression',
  'Recommend a tour package',
  'Cultural etiquette at sacred sites',
];

export default function TravelGuidePage() {
  const { destinations, travelGuideSections } = useAppData();

  const welcomeMsg = {
    id: 'msg-welcome',
    role: 'assistant',
    text: `Selam! I am Selam, your Ethiopia Travel Guide companion. Ask me about our ${destinations.length || 'featured'} destinations, Ethiopian Local Time, best travel seasons, or curated tour routes.`,
    links: [{ label: 'Explore Destinations', to: '/destinations' }],
  };

  const [messages, setMessages] = useState([welcomeMsg]);
  const [input, setInput] = useState('');
  const [phase, setPhase] = useState('idle'); // idle | thinking | speaking
  const [streamingText, setStreamingText] = useState('');
  const [pendingReply, setPendingReply] = useState(null);

  const streamRef = useRef(null);
  const streamContainerRef = useRef(null);

  useEffect(() => {
    if (streamContainerRef.current) {
      streamContainerRef.current.scrollTop = streamContainerRef.current.scrollHeight;
    }
  }, [messages, streamingText, phase]);

  useEffect(() => {
    return () => {
      if (streamRef.current) clearInterval(streamRef.current);
    };
  }, []);

  const stopTimers = () => {
    if (streamRef.current) {
      clearInterval(streamRef.current);
      streamRef.current = null;
    }
  };

  const finishImmediate = () => {
    stopTimers();
    if (pendingReply) {
      setMessages((prev) => [
        ...prev,
        { id: `msg-${Date.now()}`, role: 'assistant', text: pendingReply.text, links: pendingReply.links },
      ]);
      setPendingReply(null);
    }
    setStreamingText('');
    setPhase('idle');
  };

  const askQuestion = async (questionText) => {
    const trimmed = questionText.trim();
    if (!trimmed || phase !== 'idle') return;

    const userMsg = { id: `u-${Date.now()}`, role: 'user', text: trimmed };
    setMessages((prev) => [...prev, userMsg]);
    setInput('');
    setStreamingText('');
    setPhase('thinking');

    try {
      const res = await api.post('/api/v1/travel-guide/ask', { question: trimmed }, { auth: false });
      const reply = {
        text: res?.answer || 'I could not find an answer right now. Please try rephrasing your question.',
        links: [],
      };
      setPendingReply(reply);
      setPhase('speaking');

      const words = reply.text.split(/(\s+)/);
      let cursor = 0;

      streamRef.current = setInterval(() => {
        cursor += 2;
        if (cursor >= words.length) {
          clearInterval(streamRef.current);
          streamRef.current = null;
          setMessages((prev) => [
            ...prev,
            { id: `a-${Date.now()}`, role: 'assistant', text: reply.text, links: reply.links },
          ]);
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
    setMessages([welcomeMsg]);
    setStreamingText('');
    setPendingReply(null);
    setPhase('idle');
  };

  return (
    <div className="container py-4 py-md-5 bg-white">
      <div className="mb-4">
        <h1 className="font-display fw-bold h2 mb-1">Ethiopia Travel Guide</h1>
        <p className="text-muted small mb-0">
          Chat with Selam for answers powered by the backend AI travel guide, or review essential planning notes alongside.
        </p>
      </div>

      <div className="row g-4 align-items-start">
        <div className="col-lg-7">
          <div className="et-card overflow-hidden">
            <div className="p-3 p-md-4 border-bottom d-flex align-items-center justify-content-between gap-3" style={{ backgroundColor: 'var(--et-surface-subtle)' }}>
              <div className="d-flex align-items-center gap-3">
                <div className={`et-guide-avatar-wrap ${phase === 'speaking' ? 'is-speaking' : phase === 'thinking' ? 'is-thinking' : ''}`}>
                  <div className="et-guide-avatar-ring" />
                  <div className="et-guide-avatar">
                    <Compass size={24} />
                  </div>
                </div>
                <div>
                  <div className="d-flex align-items-center gap-2">
                    <h2 className="font-display fw-bold h5 mb-0">Selam</h2>
                    <span className="badge rounded-pill px-2.5 py-1" style={{ backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)', fontSize: '0.7rem' }}>
                      <Sparkles size={11} className="me-1" /> AI Guide Companion
                    </span>
                  </div>
                  <div className="small text-muted">
                    {phase === 'thinking'
                      ? 'Checking destination & season notes...'
                      : phase === 'speaking'
                      ? 'Answering...'
                      : 'Ready · Connected to EthioTour API'}
                  </div>
                </div>
              </div>

              <button
                type="button"
                onClick={handleResetChat}
                className="btn btn-outline-ink btn-sm d-inline-flex align-items-center gap-1"
                title="Reset conversation"
              >
                <RotateCcw size={13} /> Reset
              </button>
            </div>

            <div ref={streamContainerRef} className="et-chat-stream">
              {messages.map((msg) => (
                <div
                  key={msg.id}
                  className={`d-flex flex-column et-msg-enter ${msg.role === 'user' ? 'align-items-end' : 'align-items-start'}`}
                >
                  <div className={msg.role === 'user' ? 'et-msg-bubble-user small' : 'et-msg-bubble-bot small text-dark'} style={{ whiteSpace: 'pre-line' }}>
                    {msg.text}
                  </div>
                  {msg.links && msg.links.length > 0 && (
                    <div className="d-flex flex-wrap gap-1 mt-2">
                      {msg.links.map((lk) => (
                        <Link key={lk.to + lk.label} to={lk.to} className="btn btn-outline-ink btn-sm py-1 px-2.5" style={{ fontSize: '0.75rem' }}>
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
                    <div className="et-wave-dots" aria-label="Selam is thinking">
                      <span />
                      <span />
                      <span />
                    </div>
                  </div>
                </div>
              )}

              {phase === 'speaking' && (
                <div className="d-flex align-items-start et-msg-enter">
                  <div className="et-msg-bubble-bot small text-dark" style={{ whiteSpace: 'pre-line' }}>
                    {streamingText}
                    <span className="et-typing-caret" />
                  </div>
                </div>
              )}
            </div>

            <div className="px-3 py-2 border-top" style={{ backgroundColor: 'var(--et-surface-subtle)' }}>
              <div className="et-pills-scroll">
                {PROMPT_CHIPS.map((prompt) => (
                  <button
                    key={prompt}
                    type="button"
                    disabled={phase !== 'idle'}
                    onClick={() => askQuestion(prompt)}
                    className="et-filter-pill"
                    style={{ fontSize: '0.78rem', padding: '0.35rem 0.75rem' }}
                  >
                    {prompt}
                  </button>
                ))}
              </div>
            </div>

            <form onSubmit={handleSubmit} className="p-3 border-top bg-white d-flex gap-2">
              <input
                type="text"
                className="form-control"
                placeholder="Ask about Lalibela, weather, Ethiopian Local Time, tours..."
                value={input}
                onChange={(e) => setInput(e.target.value)}
                disabled={phase !== 'idle'}
              />
              {phase === 'idle' ? (
                <button type="submit" className="btn btn-forest px-3 d-inline-flex align-items-center gap-1 flex-shrink-0" disabled={!input.trim()}>
                  <Send size={15} /> Ask
                </button>
              ) : (
                <button type="button" onClick={finishImmediate} className="btn btn-outline-ink px-3 d-inline-flex align-items-center gap-1 flex-shrink-0">
                  <Square size={14} /> Complete
                </button>
              )}
            </form>
          </div>
        </div>

        <div className="col-lg-5 d-flex flex-column gap-3">
          {travelGuideSections.map((sec) => {
            const Icon = ICONS[sec.slug] || ShieldCheck;
            return (
              <section key={sec.id} className="et-card p-4">
                <div className="d-flex align-items-center gap-2 mb-2">
                  <span
                    className="d-inline-flex align-items-center justify-content-center rounded-3"
                    style={{ width: 32, height: 32, backgroundColor: 'var(--et-accent-soft)', color: 'var(--et-accent)' }}
                  >
                    <Icon size={17} />
                  </span>
                  <h3 className="font-display fw-bold h6 mb-0">{sec.title}</h3>
                </div>
                <p className="text-muted small mb-2">{sec.summary}</p>
                <ul className="mb-0 small d-flex flex-column gap-1 text-dark ps-3">
                  {(sec.points || []).map((pt, idx) => (
                    <li key={idx}>{pt}</li>
                  ))}
                </ul>
              </section>
            );
          })}

          <div className="et-card p-4 d-flex align-items-center justify-content-between gap-3">
            <div>
              <h5 className="font-display fw-bold h6 mb-1">Explore All Places</h5>
              <p className="text-muted small mb-0">Browse all {destinations.length} destinations &amp; safety notes.</p>
            </div>
            <Link to="/destinations" className="btn btn-forest btn-sm px-3 flex-shrink-0">Destinations</Link>
          </div>
        </div>
      </div>
    </div>
  );
}
