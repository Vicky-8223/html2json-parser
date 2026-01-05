import { Code2 } from "lucide-react"

export default function Header() {
  return (
    <header className="border-b border-border bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60 sticky top-0 z-50">
      <div className="container mx-auto px-4 h-16 flex items-center justify-between">
        <div className="flex items-center gap-3">
          <div className="w-8 h-8 bg-primary text-primary-foreground rounded flex items-center justify-center">
            <Code2 className="w-5 h-5" />
          </div>
          <span className="text-xl font-bold">HTML2JSON</span>
        </div>

        <nav className="hidden md:flex items-center gap-6 text-sm">
          <a href="#" className="text-muted-foreground hover:text-foreground transition-colors">
            Documentation
          </a>
          <a href="#" className="text-muted-foreground hover:text-foreground transition-colors">
            API
          </a>
          <a href="#" className="text-muted-foreground hover:text-foreground transition-colors">
            GitHub
          </a>
        </nav>
      </div>
    </header>
  )
}
