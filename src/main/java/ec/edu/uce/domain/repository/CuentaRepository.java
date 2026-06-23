package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.CuentaBancaria;

public interface CuentaRepository {

   public void crear (CuentaBancaria cuenta);
    public void actualizar (CuentaBancaria cuenta);
    public CuentaBancaria buscarId (Integer id);
}
