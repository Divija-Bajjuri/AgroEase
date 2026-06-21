from flask import Flask, request, jsonify
import pickle
import pandas as pd

app = Flask(__name__)

# Load trained model and encoders
model = pickle.load(open("../model/crop_model.pkl", "rb"))
soil_encoder = pickle.load(open("../model/soil_encoder.pkl", "rb"))
season_encoder = pickle.load(open("../model/season_encoder.pkl", "rb"))
crop_encoder = pickle.load(open("../model/crop_encoder.pkl", "rb"))

@app.route("/predict", methods=["POST"])
def predict_crop():
    data = request.json

    soil = soil_encoder.transform([data["soil_type"]])[0]
    season = season_encoder.transform([data["season"]])[0]
    land_size = data["land_size"]
    rainfall = data["rainfall"]

    input_df = pd.DataFrame([{
        "soil_type": soil,
        "season": season,
        "land_size": land_size,
        "rainfall": rainfall
    }])

    prediction = model.predict(input_df)
    crop = crop_encoder.inverse_transform(prediction)[0]

    return jsonify({
        "recommended_crop": crop
    })

if __name__ == "__main__":
    app.run(port=5000, debug=True)