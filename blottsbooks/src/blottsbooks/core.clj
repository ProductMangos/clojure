;; ns = namespace

(ns blottsbooks.core
  (:gen-class))

(defn say-welcome [what]
  (println "Welcome to" what "!"))

;; main = start of app
(defn -main []
  (say-welcome "Blotts Books"))
