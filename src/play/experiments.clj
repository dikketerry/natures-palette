(ns play.experiments
  (:require [quil.core :as q]
            [play.brushes :as br]))

(defn draw-dabs [state]
  ;; one base point + jittered cluster of dabs
  (let [base-x (q/random (q/width))
        base-y (q/random (q/height))
        base-w (q/random 3 33)
        base-h (q/random 3 33)]
    (dotimes [_ 1200]
      (let [x (+ base-x (q/random -18 18))
            y (+ base-y (q/random -18 18))
            w (+ base-w (q/random -6 11))
            h (+ base-h (q/random -6 11))]
        (br/dab x y w h))))
  state)