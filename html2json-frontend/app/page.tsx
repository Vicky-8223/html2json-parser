"use client"

import { useState } from "react"
import Header from "@/components/header"
import InputArea from "@/components/input-area"
import OptionsPanel from "@/components/options-panel"
import OutputArea from "@/components/output-area"
import { convertHtml, aiParseHtml } from "@/lib/api"
import { Button } from "@/components/ui/button"
import { Loader2 } from "lucide-react"

export default function Home() {
  const [htmlInput, setHtmlInput] = useState("")
  const [format, setFormat] = useState<"json" | "text" | "markdown">("json")
  const [parseMode, setParseMode] = useState<"fast" | "smart">("fast")
  const [output, setOutput] = useState("")
  const [isLoading, setIsLoading] = useState(false)
  const [error, setError] = useState("")

  const handleConvert = async () => {
    if (!htmlInput.trim()) {
      setError("Please enter some HTML to convert")
      return
    }

    setIsLoading(true)
    setError("")
    setOutput("")

    try {
      let result

      if (parseMode === "fast") {
        // Use rule-based parsing
        result = await convertHtml(htmlInput, format)
      } else {
        // Use AI parsing (with fallback message if not implemented)
        result = await aiParseHtml(htmlInput, `Convert this HTML to ${format} format`)
      }

      // Format the output based on the format type
      if (format === "json") {
        setOutput(JSON.stringify(result, null, 2))
      } else {
        setOutput(typeof result === "string" ? result : JSON.stringify(result, null, 2))
      }
    } catch (err: any) {
      setError(err.message || "An error occurred during conversion")
    } finally {
      setIsLoading(false)
    }
  }

  return (
    <div className="min-h-screen bg-background text-foreground">
      <Header />

      <main className="container mx-auto px-4 py-8 max-w-7xl">
        {/* Hero Section */}
        <div className="text-center mb-12">
          <h1 className="text-5xl md:text-6xl font-bold mb-4 text-balance">HTML to JSON Converter</h1>
          <p className="text-lg text-muted-foreground max-w-2xl mx-auto text-balance">
            Transform HTML into structured formats with rule-based parsing or AI-powered intelligence. Fast, reliable,
            and developer-friendly.
          </p>
        </div>

        {/* Main Converter Interface */}
        <div className="grid lg:grid-cols-2 gap-6 mb-8">
          {/* Input Section */}
          <div className="space-y-4">
            <InputArea value={htmlInput} onChange={setHtmlInput} />
          </div>

          {/* Output Section */}
          <div className="space-y-4">
            <OutputArea output={output} format={format} isLoading={isLoading} />
          </div>
        </div>

        {/* Options and Convert Button */}
        <div className="max-w-4xl mx-auto space-y-6">
          <OptionsPanel
            format={format}
            parseMode={parseMode}
            onFormatChange={setFormat}
            onParseModeChange={setParseMode}
          />

          <div className="flex flex-col items-center gap-4">
            <Button
              onClick={handleConvert}
              disabled={isLoading || !htmlInput.trim()}
              size="lg"
              className="w-full max-w-md h-12 text-base font-semibold"
            >
              {isLoading ? (
                <>
                  <Loader2 className="mr-2 h-5 w-5 animate-spin" />
                  Converting...
                </>
              ) : (
                "Convert"
              )}
            </Button>

            {error && (
              <div className="w-full max-w-md p-4 bg-destructive/10 border border-destructive/20 rounded-lg">
                <p className="text-sm text-destructive text-center">{error}</p>
              </div>
            )}
          </div>
        </div>

        {/* Features Section */}
        <div className="mt-20 grid md:grid-cols-3 gap-6">
          <div className="p-6 bg-card border border-border rounded-lg">
            <div className="text-2xl font-bold mb-2">Fast Parse</div>
            <p className="text-muted-foreground">
              Lightning-fast rule-based parsing using Jsoup. Perfect for standard HTML structures.
            </p>
          </div>

          <div className="p-6 bg-card border border-border rounded-lg">
            <div className="text-2xl font-bold mb-2">Smart Parse</div>
            <p className="text-muted-foreground">
              AI-powered parsing for complex HTML. Understands context and extracts meaningful data.
            </p>
          </div>

          <div className="p-6 bg-card border border-border rounded-lg">
            <div className="text-2xl font-bold mb-2">Multiple Formats</div>
            <p className="text-muted-foreground">
              Export to JSON, plain text, or Markdown. Choose the format that fits your workflow.
            </p>
          </div>
        </div>
      </main>

      {/* Footer */}
      <footer className="border-t border-border mt-20 py-8">
        <div className="container mx-auto px-4 text-center text-sm text-muted-foreground">
          <p>@Made by velvignesh2405@gmail.com</p>
        </div>
      </footer>
    </div>
  )
}
