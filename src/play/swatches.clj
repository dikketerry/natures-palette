(ns play.swatches
  (:require [quil.core :as q]
            [natures-palette.colors :as colors]))

(defn draw-color-swatches [color-list x-start y-start]
  (let [swatch-width 150
        swatch-height 50]
    (doseq [[idx {:keys [name hsb]}] (map-indexed vector color-list)]
      (let [[h s b] hsb
            x x-start
            y (+ y-start (* idx (+ swatch-height 10)))]
        (q/fill h s b)
        (q/stroke 0 0 100)
        (q/rect x y swatch-width swatch-height)
        (q/fill 0 0 0)
        (q/text-size 12)
        (q/text name (+ x swatch-width 10) (+ y 30))))))

(defn draw-swatches [state]
  (draw-color-swatches (:whites colors/colors) 50 50)
  (draw-color-swatches (:greys colors/colors) 300 50)
  (draw-color-swatches (:blacks colors/colors) 550 50)
  state)