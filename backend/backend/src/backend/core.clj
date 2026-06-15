(ns backend.core
  (:require [backend.handler :refer [app]]
            [ring.adapter.jetty :refer [run-jetty]])
  (:gen-class))

(defn -main [& args]
  (println "Servidor na porta 3006")
  (run-jetty app {:port 3006 :join? true}))