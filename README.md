# IoT Monitor — Application Android (Client MQTT)

Application mobile Android développée sous **Android Studio** permettant de visualiser en temps réel les mesures de température et l'état d'alerte publiés par le projet firmware [esp32-dht22-mqtt](https://github.com/oumniaelallaoui9-ops/esp32-dht22-mqtt).

## Configuration MQTT

* **Broker :** `broker.hivemq.com` (port `1883`)
* **Topic souscrit :** `iotmonitor/monprojet/temperature`
* **Format du payload JSON :**
  ```json
  {
    "deviceId": "esp32-labo-01",
    "temperature": 24.5,
    "unit": "C",
    "alert": false
  }
