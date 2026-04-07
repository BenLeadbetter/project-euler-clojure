(ns problem01)

(def n 208001)
(defn odd [x] (not (even? x)))
(def odd-squares (map #(* % %) (filter odd (range n))))
(def solution (reduce + odd-squares))
(println solution)

