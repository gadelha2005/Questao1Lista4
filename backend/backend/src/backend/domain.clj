(ns backend.domain)

(defn quantidade-numeros-positivos [lista]
  (count (filter pos? lista)))

