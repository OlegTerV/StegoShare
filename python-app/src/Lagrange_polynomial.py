from fastapi import FastAPI
from pydantic import BaseModel
import logging
import galois

logging.basicConfig(level=logging.INFO)
logging.info("Приложение запущено")

app = FastAPI()
class request_data(BaseModel):
    x_row: list[int]
    y_row: list[int]
    coeffs: list[int]
    field: int

@app.post("/lagrange")
async def coding_fun(data: request_data):
    GF = galois.GF(data.field)
    x = GF(data.x_row)
    y = GF(data.y_row)
    poly = galois.lagrange_poly(x, y)
    try:
        result_array = [int(val) for val in poly.coeffs]
    except:
        result_array = []
    return {"x_row": data.x_row, "y_row": data.y_row, "coeffs": result_array, "field": data.field }