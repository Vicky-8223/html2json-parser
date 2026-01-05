"use client"

import { Label } from "@/components/ui/label"
import { Textarea } from "@/components/ui/textarea"

interface InputAreaProps {
  value: string
  onChange: (value: string) => void
}

export default function InputArea({ value, onChange }: InputAreaProps) {
  return (
    <div className="h-full flex flex-col">
      <Label htmlFor="html-input" className="text-base font-semibold mb-3">
        Paste your HTML here
      </Label>
      <Textarea
        id="html-input"
        value={value}
        onChange={(e) => onChange(e.target.value)}
        placeholder="<table><tr><td>John</td><td>95</td></tr></table>"
        className="flex-1 min-h-[400px] font-mono text-sm bg-card border-border shadow-lg resize-none"
      />
      <div className="mt-2 text-xs text-muted-foreground">{value.length} characters</div>
    </div>
  )
}
