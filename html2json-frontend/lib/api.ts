// API configuration
const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8080"

interface ConvertResponse {
  success: boolean
  format: string
  data: any
  message: string
}

interface AIParseResponse {
  success: boolean
  format: string
  data: any
  message: string
}

/**
 * Convert HTML using rule-based parsing (Fast Parse)
 */
export async function convertHtml(html: string, format: "json" | "text" | "markdown"): Promise<any> {
  try {
    const response = await fetch(`${API_BASE_URL}/api/convert`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ html, format }),
    })

    if (!response.ok) {
      const errorData = await response.json().catch(() => ({}))
      throw new Error(errorData.message || `HTTP error! status: ${response.status}`)
    }

    const data: ConvertResponse = await response.json()

    if (!data.success) {
      throw new Error(data.message || "Conversion failed")
    }

    return data.data
  } catch (error) {
    if (error instanceof Error) {
      throw error
    }
    throw new Error("Failed to connect to the backend. Make sure the server is running on port 8080.")
  }
}

/**
 * Convert HTML using AI-powered parsing (Smart Parse)
 */
export async function aiParseHtml(html: string, instruction: string): Promise<any> {
  try {
    const response = await fetch(`${API_BASE_URL}/api/ai-parse`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ html, instruction }),
    })

    if (!response.ok) {
      const errorData = await response.json().catch(() => ({}))
      throw new Error(errorData.message || `HTTP error! status: ${response.status}`)
    }

    const data: AIParseResponse = await response.json()

    // Check if AI parsing is not yet implemented
    if (!data.success && data.message?.includes("not implemented")) {
      throw new Error(
        "AI parsing is coming soon! This feature is currently under development. Please use Fast Parse mode for now.",
      )
    }

    if (!data.success) {
      throw new Error(data.message || "AI parsing failed")
    }

    return data.data
  } catch (error) {
    if (error instanceof Error) {
      throw error
    }
    throw new Error("Failed to connect to the backend. Make sure the server is running on port 8080.")
  }
}

/**
 * Check backend health status
 */
export async function checkHealth(): Promise<any> {
  try {
    const response = await fetch(`${API_BASE_URL}/api/health`)
    return await response.json()
  } catch (error) {
    throw new Error("Backend is not reachable")
  }
}
