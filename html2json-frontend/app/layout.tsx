import type React from "react";
import { Poppins } from "next/font/google";
import "./globals.css";

// Import Poppins as sans and mono variants
const poppinsSans = Poppins({
  subsets: ["latin"],
  weight: ["400", "700"], // optional weights
  variable: "--font-poppins-sans",
});

export const metadata = {
  title: "HTML2JSON - Convert HTML to Multiple Formats",
  description:
    "Professional HTML converter tool supporting JSON, Text, and Markdown formats with AI-powered parsing",
  generator: "v0.app",
};

export default function RootLayout({
  children,
}: {
  children: React.ReactNode;
}) {
  return (
    <html lang="en" className={poppinsSans.variable}>
      <body className="font-sans antialiased">{children}</body>
    </html>
  );
}
