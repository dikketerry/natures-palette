(ns play.core
  (:require [quil.core :as q]
            [quil.middleware :as m]
            [natures-palette.colors :as clr]
            [play.brushes :as br]
            [play.swatches :as sw]
            [play.experiments :as ex]))

(defn settings []
  (q/smooth 8)
  ;(q/size 800 1200)
  )

(defn setup []
  (q/frame-rate 1)
  (q/color-mode :hsb 360 100 100 100)
  (q/no-loop)
  {:mode :dabs})  ;; choose :swatches or :dabs

(defn update-state [state]
  ; Update sketch state by changing circle color and position.
  ;{:color (mod (+ (:color state) 0.7) 255)
  ; :angle (+ (:angle state) 0.1)}

  ;; keep whatever is in state (like :mode)
  state)

(defn draw-state [state]
  ; set background
  ;(q/background 240 0 30 100) ; grey
  (q/background 0 0 95 100) ; light
  (case (:mode state)
    :swatches (sw/draw-swatches state)
    :dabs (ex/draw-dabs state)
  state))

(q/defsketch natures-palette
  :title "nature's palette color testing"
  :size [800 1200]
  ;:settings settings
  :setup setup
  :update update-state
  :draw draw-state
  ;:features [:keep-on-top]
  ; This sketch uses functional-mode middleware.
  ; Check quil wiki for more info about middlewares and particularly
  ; fun-mode.
  :middleware [m/fun-mode])