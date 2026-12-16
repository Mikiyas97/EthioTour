import { Fragment } from 'react';
import { Link } from 'react-router-dom';
import { parseMarkdownBlocks, tokenizeInline } from '../../services/markdown';

function InlineContent({ text }) {
  const tokens = tokenizeInline(text);
  return tokens.map((tok, idx) => {
    if (tok.type === 'strong') return <strong key={idx}>{tok.value}</strong>;
    if (tok.type === 'em') return <em key={idx}>{tok.value}</em>;
    if (tok.type === 'code') {
      return (
        <code key={idx} className="px-1 rounded bg-white border" style={{ fontSize: '0.85em' }}>
          {tok.value}
        </code>
      );
    }
    if (tok.type === 'link') {
      if (tok.href.startsWith('/')) {
        return (
          <Link key={idx} to={tok.href} className="fw-semibold" style={{ color: 'var(--et-accent)' }}>
            {tok.label}
          </Link>
        );
      }
      return (
        <a
          key={idx}
          href={tok.href}
          target="_blank"
          rel="noopener noreferrer"
          className="fw-semibold"
          style={{ color: 'var(--et-accent)' }}
        >
          {tok.label}
        </a>
      );
    }
    return <Fragment key={idx}>{tok.value}</Fragment>;
  });
}

export default function ChatMarkdown({ text, suffix = null }) {
  const blocks = parseMarkdownBlocks(text);
  if (blocks.length === 0) {
    return suffix;
  }

  return (
    <div className="et-chat-md">
      {blocks.map((block, idx) => {
        const isLast = idx === blocks.length - 1;
        if (block.type === 'hr') {
          return <hr key={idx} className="my-2 opacity-25" />;
        }
        if (block.type === 'heading') {
          return (
            <div key={idx} className="et-chat-md-heading">
              <InlineContent text={block.text} />
              {isLast && suffix}
            </div>
          );
        }
        if (block.type === 'ul' || block.type === 'ol') {
          const ListTag = block.type === 'ol' ? 'ol' : 'ul';
          return (
            <ListTag key={idx} className="et-chat-md-list">
              {block.items.map((item, itemIdx) => (
                <li key={itemIdx} className={item.nested ? 'et-chat-md-nested' : ''}>
                  <InlineContent text={item.text} />
                  {isLast && itemIdx === block.items.length - 1 && suffix}
                </li>
              ))}
            </ListTag>
          );
        }
        return (
          <p key={idx} className="et-chat-md-p">
            <InlineContent text={block.text} />
            {isLast && suffix}
          </p>
        );
      })}
    </div>
  );
}
