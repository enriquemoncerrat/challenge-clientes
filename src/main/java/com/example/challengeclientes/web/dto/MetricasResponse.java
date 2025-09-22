package com.example.challengeclientes.web.dto;



public class MetricasResponse {

        private double promedioEdad;
        private double desviacionEstandarEdad;
        private long total;

        public double getPromedioEdad() {
            return promedioEdad;
        }

        public void setPromedioEdad(double promedioEdad) {
            this.promedioEdad = promedioEdad;
        }

        public double getDesviacionEstandarEdad() {
            return desviacionEstandarEdad;
        }

        public void setDesviacionEstandarEdad(double desviacionEstandarEdad) {
            this.desviacionEstandarEdad = desviacionEstandarEdad;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }
    }

