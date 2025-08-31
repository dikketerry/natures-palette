(ns play.brushes
  (:require [quil.core :as q]
            [natures-palette.colors :as colors]))

(defn pick-color []
  ;; picks a random color from the :reds palette as a start
  (let [palette (:greys colors/colors)
        color-entry (rand-nth palette)
        [h s b] (:hsb color-entry)]
    (q/fill h s b 80))) ; add transparency

(defn dab
  ;; draws single ellipse 'dab' at (x,y) with width w, height h, using a color
  ;; from palette
  [x y w h]
  (pick-color)
  (q/no-stroke)
  (q/ellipse x y w h)
  )
