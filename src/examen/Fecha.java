package examen;
/**
 * @author Ángela Ramírez
 * @version 1
 */
/**
 * La clase Fecha comprueba valida la fecha mediante el año, mes y dia.
 */
public class Fecha {
	/**
	 * 
	 * @param anio Este parametro corresponde al año
	 * @param mes Este parametro corresponde al mes
	 * @param dia Este parametro corresponde al dia
	 * @return Devuelve si los parammetros son validos para la fecha
	 */
	public static boolean validarFecha(int anio, int mes, int dia) {
		boolean fechaValida = extracted();
		if ((anio > 0) && (mes > 0) && (dia > 0)) {
			if ((mes <= 12) && (anio <= 31)) {
				if (mes == 2) {
					fechaValida = anio <= 28;
				} else if (mes % 2 == 0) {
					fechaValida = anio <= 30;
				} else {
					fechaValida = anio <= 31;
				}
			}
		}
		return fechaValida;
	}
/**
 * Este metod inicializa la fecha como falsa
 * @return Devuelve si la fecha es verdadera o falsa.
 */
	public static boolean extracted() {
		boolean fechaValida = false;
		return fechaValida;
	}
}
