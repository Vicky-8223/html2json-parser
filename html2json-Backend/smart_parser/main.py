from fastapi import FastAPI
from pydantic import BaseModel
from transformers import pipeline

app = FastAPI()

model_name ="microsoft/phi-2"
nlp=pipeline("text2text-generation",model=model_name)

class AIParseRequest(BaseModel):
    html:str
    instruction: str

@app.post("/api/ai-parse")
def ai_parse(request: AIParseRequest):
    prompt = f"""
    You are a structured data extractor.
    Extract structured JSON data from the following HTML according to the user's instruction.
    HTML:
    {request.html}
    Instruction:
    {request.instruction}  
    Return only valid JSON as output. No explanations, no extra text.
     """

    result=nlp(prompt,max_length=512)[0]["generated_text"]
    return {"Success": True, "result": result}

