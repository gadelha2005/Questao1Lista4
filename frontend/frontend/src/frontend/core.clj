(ns frontend.core
  (:require [frontend.api :as api])
  (:gen-class))

(defn ler-numeros [quantidade]
  (mapv (fn [_] (Double/parseDouble (read-line))) (range quantidade)))

(defn exibir-menu []
  (println "")
  (println "1. Digitar 6 numeros")
  (println "2. Sair")
  (println "Escolha uma opcao: "))

(defn executar-opcao [opcao]
  (cond
    (= opcao "1")
    (do
      (println "Digite 6 numeros: ")
      (let [lista (ler-numeros 6)
            response (api/get-positivos lista)]
        (println (:response response) "valores positivos")))
    (= opcao "2")
    (println "Saindo")
    
    :else
    (println "Opcao invalida")))

(defn iniciar []
  (exibir-menu)
  (let [opcao (read-line)]
    (when (not= opcao "2")
      (executar-opcao opcao)
      (recur))))

(defn -main [& args]
  (iniciar))