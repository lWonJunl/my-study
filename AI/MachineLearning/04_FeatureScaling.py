from sklearn.datasets import load_wine
from sklearn.model_selection import train_test_split
from sklearn.neighbors import KNeighborsClassifier
from sklearn.preprocessing import StandardScaler

# Wine 데이터셋 불러오기
X, y = load_wine(return_X_y=True)

# 학습 및 테스트 데이터 분리
X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.25, random_state=42, stratify=y
)

# 1. 표준화하지 않은 KNN 모델
model_1 = KNeighborsClassifier(n_neighbors=5)
model_1.fit(X_train, y_train)

predictions_1 = model_1.predict(X_test)
accuracy_1 = model_1.score(X_test, y_test)

print("Accuracy(1):", accuracy_1)

# 2. 특성 표준화
scaler = StandardScaler()

X_train_scaled = scaler.fit_transform(X_train)
X_test_scaled = scaler.transform(X_test)

# 3. 표준화한 KNN 모델
model_2 = KNeighborsClassifier(n_neighbors=5)
model_2.fit(X_train_scaled, y_train)

predictions_2 = model_2.predict(X_test_scaled)
accuracy_2 = model_2.score(X_test_scaled, y_test)

print("Accuracy(2):", accuracy_2)