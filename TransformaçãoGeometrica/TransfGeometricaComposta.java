package TransformaçãoGeometrica;

import ponto.Ponto;
/**
 * Escreva uma descrição da classe Matrizes aqui.
 * 
 * @author Guilherme Pequeneza, Pedro Cione, Joao Batistella 
 * @version 29/09/2026
 */
public class TransfGeometricaComposta {
    public static double [] espelhamentoRetaQquer(double x, double y, Ponto p1, Ponto p2){
        double[] resultado = new double[3];
        double xy[] = {x, y, 1};
        double x1 = p1.getX();
        double y1 = p1.getY();
        double x2 = p2.getX();
        double y2 = p2.getY();
        double theta = Math.atan((y2- y1)/(x2-x1));
        double[][] trans_1 = {
                {1, 0, -x1},
                {0, 1, -y1},
                {0, 0, 1}
            };
        double[][] rot_2 = {
                {Math.cos(-theta), -Math.sin(-theta), 0},
                {Math.sin(-theta), Math.cos(-theta), 0},
                {0, 0, 1}
            };
        double[][] espX_3 = {
                {1, 0, 0},
                {0, -1, 0},
                {0, 0, 1}
            };
        double[][] rot_4 = {
                {Math.cos(theta), -Math.sin(theta), 0},
                {Math.sin(theta), Math.cos(theta), 0},
                {0, 0, 1}
            };
        double[][] trans_5 = {
                {1, 0, x1},
                {0, 1, y1},
                {0, 0, 1}
            };

        resultado = Matrizes.multiplicarMatrizVetor(Matrizes.multiplicarMatrizes3x3(Matrizes.multiplicarMatrizes3x3(Matrizes.multiplicarMatrizes3x3(Matrizes.multiplicarMatrizes3x3(trans_5, rot_4), espX_3), rot_2), trans_1), xy);

        return resultado;
    }
}

