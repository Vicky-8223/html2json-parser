"use client"

import { Label } from "@/components/ui/label"
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select"
import { Switch } from "@/components/ui/switch"

interface OptionsPanelProps {
  format: "json" | "text" | "markdown"
  parseMode: "fast" | "smart"
  onFormatChange: (format: "json" | "text" | "markdown") => void
  onParseModeChange: (mode: "fast" | "smart") => void
}

export default function OptionsPanel({ format, parseMode, onFormatChange, onParseModeChange }: OptionsPanelProps) {
  return (
    <div className="bg-card border border-border rounded-lg p-6 shadow-lg">
      <div className="grid md:grid-cols-2 gap-6">
        {/* Format Selection */}
        <div className="space-y-3">
          <Label htmlFor="format-select" className="text-base font-semibold">
            Output Format
          </Label>
          <Select value={format} onValueChange={onFormatChange}>
            <SelectTrigger id="format-select" className="w-full">
              <SelectValue placeholder="Select format" />
            </SelectTrigger>
            <SelectContent>
              <SelectItem value="json">JSON</SelectItem>
              <SelectItem value="text">Plain Text</SelectItem>
              <SelectItem value="markdown">Markdown</SelectItem>
            </SelectContent>
          </Select>
          <p className="text-xs text-muted-foreground">Choose how you want your HTML converted</p>
        </div>

        {/* Parse Mode Toggle */}
        <div className="space-y-3">
          <Label htmlFor="parse-mode" className="text-base font-semibold">
            Parse Mode
          </Label>
          <div className="flex items-center justify-between p-4 bg-secondary rounded-lg">
            <div className="flex flex-col">
              <span className="text-sm font-medium">{parseMode === "fast" ? "Fast Parse" : "Smart Parse"}</span>
              <span className="text-xs text-muted-foreground">
                {parseMode === "fast" ? "Rule-based (Jsoup)" : "AI-powered"}
              </span>
            </div>
            <Switch
              id="parse-mode"
              checked={parseMode === "smart"}
              onCheckedChange={(checked) => onParseModeChange(checked ? "smart" : "fast")}
            />
          </div>
          <p className="text-xs text-muted-foreground">
            {parseMode === "fast" ? "Lightning-fast rule-based parsing" : "AI understands complex structures"}
          </p>
        </div>
      </div>
    </div>
  )
}
