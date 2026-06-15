(ns frontend.api
  (:require [clj-http.client :as http]
            [cheshire.core :refer [parse-string generate-string]]))

(def backend-url "http://localhost:3006")

(defn get-positivos [numeros]
  (let [body (:body (http/post (str backend-url "/positivos")
                               {:body (generate-string {:numeros numeros})
                                :content-type :json
                                :as :text}))]
    (parse-string body true)))
