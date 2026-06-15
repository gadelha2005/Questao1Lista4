(ns backend.handler 
  (:require [compojure.core :refer [defroutes POST]]
            [compojure.route :as route]
            [ring.middleware.json :refer [wrap-json-body]]
            [ring.middleware.defaults :refer [wrap-defaults api-defaults]]
            [cheshire.core :refer [generate-string]]
            [backend.domain :as domain]
            ))

(defn como-json [conteudo & [status]]
  {:status (or status 200)
   :headers {"Contenty-Type" "application/json; charset=utf-8"}
   :body (generate-string conteudo)})

(defroutes app-routes
  (POST "/positivos" request
    (let [numeros (:numeros (:body request))
          response (domain/quantidade-numeros-positivos numeros)]
      (como-json {:response response})))
  (route/not-found (como-json {:mensagem "Recurso não encontrado"} 404)))

(def app
  (-> app-routes
      (wrap-json-body {:keywords? true})
      (wrap-defaults api-defaults)))