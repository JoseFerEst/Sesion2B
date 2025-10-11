package pkg;

public class Empleado {
	float salarioBase = 0;
	float primas = 0;
	float extras = 0;
	
	public Empleado() {
		
	}
	

	public float calculoNominaBruta(TipoEmpleado tipo, float ventasMes, float horasExtras) {
		
		//determinar salario base
		if(tipo == TipoEmpleado.Encargado)
			salarioBase = 2500;
		else if(tipo == TipoEmpleado.Vendedor)
			salarioBase = 2000;
		else {
			salarioBase = -1f;
		}
		
		//determinar las primas
		if(ventasMes >= 1500f)
			primas = 200f;
		else if(ventasMes >= 1000f)
			primas = 100f;
		else if(ventasMes < 0f)
			primas = -1f;
		
		if(horasExtras < 0f)
			extras = -1f;
		else if (horasExtras >= 0f)
			extras = horasExtras*30;
		
		if(salarioBase == -1f || primas == -1f || extras == -1f)
			return -1f;
		
		return salarioBase + primas + extras;
	}
	
	public float calculoNominaNeta(float nominaBruta){
		float retencion = 0;
		
		if(nominaBruta > 2100f && nominaBruta < 2500f) 
			retencion = 0.15f;
		else if(nominaBruta >= 2500f)
			retencion = 0.18f;
		else if(nominaBruta < 0f)
			retencion = -1f;
		
		if(retencion == -1f)
			return -1f;
		
		return nominaBruta * (1 - retencion);
		
	}
}
