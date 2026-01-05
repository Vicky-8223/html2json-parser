import torch
from transformers import AutoTokenizer, AutoModelForCausalLM
from peft import PeftModel

# Path to your LoRA folder
lora_path = "smart-parser-lora"
base_model_name = "microsoft/phi-2"  # Phi-2 base

# 1️⃣ Load base model
device = "cpu"
model = AutoModelForCausalLM.from_pretrained(
    base_model_name,
    device_map=None,
    torch_dtype=torch.float16 if device=="cuda" else torch.float32
)

# 2️⃣ Apply LoRA weights
model = PeftModel.from_pretrained(model, lora_path)

# 3️⃣ Load tokenizer
tokenizer = AutoTokenizer.from_pretrained(base_model_name)

# 4️⃣ Move model to device
model.to(device)
model.eval()

# 5️⃣ Function to parse HTML
def parse_html(html_snippet, instruction):
    prompt = f"{html_snippet}\nInstruction: {instruction}"
    inputs = tokenizer(prompt, return_tensors="pt").to(device)

    with torch.no_grad():
        outputs = model.generate(
            **inputs,
            max_new_tokens=200,
            do_sample=False
        )
    return tokenizer.decode(outputs[0], skip_special_tokens=True)

# 6️⃣ Test
html_example = "<div><p>Apple $3</p><p>Banana $2</p></div>"
instruction = "Extract all product names and prices as JSON"

result = parse_html(html_example, instruction)
print("Generated JSON:\n", result)
