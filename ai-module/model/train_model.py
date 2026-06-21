import pandas as pd
from sklearn.tree import DecisionTreeClassifier
from sklearn.preprocessing import LabelEncoder
import pickle

# Load dataset
data = pd.read_csv("../dataset/crop_data.csv")

# Encode text data into numbers
soil_encoder = LabelEncoder()
season_encoder = LabelEncoder()
crop_encoder = LabelEncoder()

data['soil_type'] = soil_encoder.fit_transform(data['soil_type'])
data['season'] = season_encoder.fit_transform(data['season'])
data['crop'] = crop_encoder.fit_transform(data['crop'])

# Features and target
X = data[['soil_type', 'season', 'land_size', 'rainfall']]
y = data['crop']

# Train Decision Tree model
model = DecisionTreeClassifier()
model.fit(X, y)

# Save model and encoders
pickle.dump(model, open("crop_model.pkl", "wb"))
pickle.dump(soil_encoder, open("soil_encoder.pkl", "wb"))
pickle.dump(season_encoder, open("season_encoder.pkl", "wb"))
pickle.dump(crop_encoder, open("crop_encoder.pkl", "wb"))

print("AI Crop Recommendation model trained successfully!")