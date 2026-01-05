# HTML2JSON Frontend

A modern, professional web application for converting HTML to multiple formats (JSON, Text, Markdown) with both rule-based and AI-powered parsing options.

## 🚀 Features

- **Dual Parse Modes**
  - Fast Parse: Lightning-fast rule-based parsing using Jsoup
  - Smart Parse: AI-powered intelligent parsing (coming soon)

- **Multiple Output Formats**
  - JSON: Structured data representation
  - Plain Text: Clean text extraction
  - Markdown: Formatted markdown output

- **Developer-Friendly UI**
  - Large input/output areas with syntax highlighting
  - Copy to clipboard functionality
  - Download converted files
  - Real-time character and line counting
  - Responsive design for all devices

- **Modern Design**
  - Sleek black and white monochrome theme
  - Smooth animations and transitions
  - Professional developer tool aesthetic

## 📋 Prerequisites

- Node.js 18+ or higher
- Backend API running on `http://localhost:8080` (see backend README)

## 🛠️ Installation & Setup

### 1. Install Dependencies

\`\`\`bash
npm install
\`\`\`

### 2. Configure Environment Variables

Create a `.env.local` file in the root directory:

\`\`\`env
NEXT_PUBLIC_API_URL=http://localhost:8080
\`\`\`

For production, update this to your deployed backend URL.

### 3. Run Development Server

\`\`\`bash
npm run dev
\`\`\`

The application will start on [http://localhost:3000](http://localhost:3000)

## 🏗️ Project Structure

\`\`\`
├── app/
│   ├── layout.tsx          # Root layout with fonts
│   ├── page.tsx            # Main converter page
│   └── globals.css         # Global styles and theme
├── components/
│   ├── header.tsx          # App header
│   ├── input-area.tsx      # HTML input textarea
│   ├── options-panel.tsx   # Format and mode selection
│   └── output-area.tsx     # Converted output display
├── lib/
│   └── api.ts              # Backend API integration
└── .env.local              # Environment configuration
\`\`\`

## 🎯 Usage

1. **Paste HTML**: Enter or paste your HTML code in the input area
2. **Select Format**: Choose output format (JSON, Text, or Markdown)
3. **Choose Parse Mode**: 
   - Fast Parse for standard HTML structures
   - Smart Parse for complex, AI-powered parsing
4. **Convert**: Click the Convert button
5. **Copy or Download**: Use the buttons to copy or download your converted output

## 🔧 Configuration

### Backend URL

The frontend connects to the backend API using the `NEXT_PUBLIC_API_URL` environment variable. 

**Development:**
\`\`\`env
NEXT_PUBLIC_API_URL=http://localhost:8080
\`\`\`

**Production:**
\`\`\`env
NEXT_PUBLIC_API_URL=https://your-backend-api.com
\`\`\`

### CORS Configuration

Ensure your backend has CORS enabled for your frontend URL. The backend should allow:
- `http://localhost:3000` (development)
- Your production frontend URL

## 📦 Build for Production

\`\`\`bash
npm run build
npm start
\`\`\`

## 🚀 Deployment

### Deploy to Vercel (Recommended)

1. Push your code to GitHub
2. Import your repository in Vercel
3. Add environment variable:
   - `NEXT_PUBLIC_API_URL`: Your backend API URL
4. Deploy!

### Deploy to Other Platforms

The app is a standard Next.js application and can be deployed to any platform that supports Next.js:
- Netlify
- AWS Amplify
- Railway
- Render

## 🎨 Customization

### Theme Colors

Edit `app/globals.css` to customize the color scheme:

\`\`\`css
--color-background: 0 0% 0%;      /* Pure black */
--color-foreground: 0 0% 98%;     /* Off-white */
--color-primary: 0 0% 98%;        /* Primary accent */
\`\`\`

### Fonts

Fonts are configured in `app/layout.tsx`. The app uses:
- Geist Sans for UI text
- Geist Mono for code

## 🐛 Troubleshooting

### Backend Connection Issues

If you see "Failed to connect to the backend":
1. Ensure the backend is running on port 8080
2. Check CORS configuration in the backend
3. Verify `NEXT_PUBLIC_API_URL` is set correctly

### AI Parse Not Working

The AI parsing feature is a placeholder in the backend. You'll see a message indicating it's coming soon. Use Fast Parse mode for now.

## 📄 License

MIT License - feel free to use this project for any purpose.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

---

**Built with Next.js 15, React 19, and Tailwind CSS v4**
