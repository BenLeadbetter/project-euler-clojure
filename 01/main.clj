(ns problem01)

(def n 1000)
(defn multiple-of [n, x] (= (mod x n) 0))
(defn multiple-of-3-or-5 [x] (or (multiple-of 3 x) (multiple-of 5 x)))
(def multiples-of-3-or-5-less-than-n (filter multiple-of-3-or-5 (range n)))
(def solution (reduce + multiples-of-3-or-5-less-than-n))
(println solution)
