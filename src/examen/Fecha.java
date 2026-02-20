package examen;

public class Fecha {
	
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

	public static boolean extracted() {
		boolean fechaValida = false;
		return fechaValida;
	}
}
