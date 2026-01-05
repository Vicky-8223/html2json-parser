"use client"

import { Label } from "@/components/ui/label"
import { Button } from "@/components/ui/button"
import { Copy, Download, Loader2 } from "lucide-react"
import { useState } from "react"

interface OutputAreaProps {
  output: string
  format: string
  isLoading: boolean
}

export default function OutputArea({ output, format, isLoading }: OutputAreaProps) {
  const [copied, setCopied] = useState(false)

  const handleCopy = async () => {
    await navigator.clipboard.writeText(output)
    setCopied(true)
    setTimeout(() => setCopied(false), 2000)
  }

  const handleDownload = () => {
    const blob = new Blob([output], { type: "text/plain" })
    const url = URL.createObjectURL(blob)
    const a = document.createElement("a")
    a.href = url
    a.download = `converted.${format === "json" ? "json" : format === "markdown" ? "md" : "txt"}`
    document.body.appendChild(a)
    a.click()
    document.body.removeChild(a)
    URL.revokeObjectURL(url)
  }

  return (
    <div className="h-full flex flex-col">
      <div className="flex items-center justify-between mb-3">
        <Label className="text-base font-semibold">Output</Label>
        {output && !isLoading && (
          <div className="flex gap-2">
            <Button variant="outline" size="sm" onClick={handleCopy} className="gap-2 bg-transparent">
              <Copy className="w-4 h-4" />
              {copied ? "Copied!" : "Copy"}
            </Button>
            <Button variant="outline" size="sm" onClick={handleDownload} className="gap-2 bg-transparent">
              <Download className="w-4 h-4" />
              Download
            </Button>
          </div>
        )}
      </div>

      <div className="flex-1 min-h-[400px] bg-card border border-border rounded-lg shadow-lg overflow-hidden">
        {isLoading ? (
          <div className="h-full flex items-center justify-center">
            <div className="text-center space-y-4">
              <Loader2 className="w-8 h-8 animate-spin mx-auto text-muted-foreground" />
              <p className="text-sm text-muted-foreground">Converting your HTML...</p>
            </div>
          </div>
        ) : output ? (
          <pre className="p-4 h-full overflow-auto font-mono text-sm syntax-highlight">{output}</pre>
        ) : (
          <div className="h-full flex items-center justify-center">
            <p className="text-muted-foreground text-sm">Your converted output will appear here</p>
          </div>
        )}
      </div>

      {output && !isLoading && (
        <div className="mt-2 text-xs text-muted-foreground">
          {output.split("\n").length} lines • {output.length} characters
        </div>
      )}
    </div>
  )
}
