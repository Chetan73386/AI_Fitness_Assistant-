import React, { useState } from 'react';

function ChatBot() {
  const [isOpen, setIsOpen] = useState(false);
  const [messages, setMessages] = useState([
    { type: 'bot', text: 'Hello! I\'m your FitAI Assistant. How can I help you today?' }
  ]);
  const [input, setInput] = useState('');

  const handleSendMessage = () => {
    if (input.trim()) {
      const newMessages = [
        ...messages,
        { type: 'user', text: input }
      ];
      setMessages(newMessages);
      setInput('');

      // Simulate bot response
      setTimeout(() => {
        setMessages([
          ...newMessages,
          { type: 'bot', text: 'Thanks for your message! I\'m processing your request...' }
        ]);
      }, 500);
    }
  };

  return (
    <div className="chatbot-container" style={{
      position: 'fixed',
      bottom: '20px',
      right: '20px',
      width: '350px',
      height: isOpen ? '500px' : '60px',
      backgroundColor: 'white',
      borderRadius: '8px',
      boxShadow: '0 4px 12px rgba(0, 0, 0, 0.15)',
      display: 'flex',
      flexDirection: 'column',
      transition: 'height 0.3s'
    }}>
      <div style={{
        backgroundColor: '#282c34',
        color: 'white',
        padding: '1rem',
        borderRadius: '8px 8px 0 0',
        cursor: 'pointer',
        display: 'flex',
        justifyContent: 'space-between',
        alignItems: 'center'
      }} onClick={() => setIsOpen(!isOpen)}>
        <span>FitAI Assistant</span>
        <span>{isOpen ? '−' : '+'}</span>
      </div>

      {isOpen && (
        <>
          <div style={{
            flex: 1,
            overflowY: 'auto',
            padding: '1rem',
            borderBottom: '1px solid #eee'
          }}>
            {messages.map((msg, idx) => (
              <div
                key={idx}
                style={{
                  marginBottom: '1rem',
                  textAlign: msg.type === 'user' ? 'right' : 'left'
                }}
              >
                <div style={{
                  display: 'inline-block',
                  backgroundColor: msg.type === 'user' ? '#61dafb' : '#f0f0f0',
                  color: msg.type === 'user' ? '#282c34' : '#333',
                  padding: '0.75rem',
                  borderRadius: '8px',
                  maxWidth: '80%'
                }}>
                  {msg.text}
                </div>
              </div>
            ))}
          </div>

          <div style={{
            padding: '1rem',
            display: 'flex',
            gap: '0.5rem'
          }}>
            <input
              type="text"
              value={input}
              onChange={(e) => setInput(e.target.value)}
              onKeyPress={(e) => e.key === 'Enter' && handleSendMessage()}
              placeholder="Ask me anything..."
              style={{
                flex: 1,
                padding: '0.5rem',
                border: '1px solid #ddd',
                borderRadius: '4px'
              }}
            />
            <button onClick={handleSendMessage}>Send</button>
          </div>
        </>
      )}
    </div>
  );
}

export default ChatBot;
