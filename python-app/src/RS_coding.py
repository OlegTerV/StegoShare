from fastapi import FastAPI
from pydantic import BaseModel
from reedsolo import RSCodec, ReedSolomonError
import logging
import math

logging.basicConfig(level=logging.INFO)
logging.info("Приложение запущено")

app = FastAPI()

class request_data(BaseModel):
    redundancy: int
    data: list[int]

@app.post("/coding")
async def coding_fun(data: request_data):
    result_array = []
    user_data = data.data
    help_sum = data.redundancy + len(data.data)
    data_redundancy_part = data.redundancy
    data_len_part = len(data.data)
    block_count = 0
    while (help_sum > 255):
        data_redundancy_part =  math.ceil(data_redundancy_part / 2)
        data_len_part =  math.ceil(data_len_part / 2)
        help_sum = data_redundancy_part + data_len_part
        block_count += 1

    remainder_redundancy = data.redundancy
    remainder_data_len = len(data.data)
    for i in range(2**block_count):
        if (remainder_redundancy >= data_redundancy_part):
            current_redundancy = data_redundancy_part
        else:
            current_redundancy = remainder_redundancy
        remainder_redundancy -= current_redundancy

        if (remainder_data_len >= data_len_part):
            current_data_len = data_len_part
        else:
            current_data_len = remainder_data_len
        remainder_data_len -= data_len_part
        embedded_data = user_data[:current_data_len]
        del user_data[:current_data_len]

        rsc = RSCodec(current_redundancy)
        result = bytes(rsc.encode(embedded_data))
        for val in result:
            result_array.append(val)

    #logging.info(result_array)
    return {"redundancy": data.redundancy, "data": result_array}

@app.post("/decoding")
async def decoding_fun(data: request_data):
    result_array = []
    user_data = data.data
    data_without_redundancy = len(data.data) - data.redundancy

    help_sum = len(data.data)
    data_redundancy_part = data.redundancy
    data_len_part = data_without_redundancy
    block_count = 0
    while (help_sum > 255):
        data_redundancy_part =  math.ceil(data_redundancy_part / 2)
        data_len_part =  math.ceil(data_len_part / 2)
        help_sum = data_redundancy_part + data_len_part
        block_count += 1

    remainder_redundancy = data.redundancy
    remainder_data_len = data_without_redundancy
    for i in range(2**block_count):
        if (remainder_redundancy >= data_redundancy_part):
            current_redundancy = data_redundancy_part
        else:
            current_redundancy = remainder_redundancy
        remainder_redundancy -= current_redundancy

        if (remainder_data_len >= data_len_part):
            current_data_len = data_len_part
        else:
            current_data_len = remainder_data_len
        remainder_data_len -= data_len_part

        current_embedded_data = user_data[:current_data_len + current_redundancy]
        del user_data[:current_data_len + current_redundancy]


        rsc = RSCodec(current_redundancy)
        result = bytes(rsc.decode(current_embedded_data)[0])
        for val in result:
            result_array.append(val)
    #logging.info(result_array)
    
    return {"redundancy": data.redundancy, "data": result_array}