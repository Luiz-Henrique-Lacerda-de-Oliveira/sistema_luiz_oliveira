/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import bean.LhloUsuarios;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author u06769516195
 */
public class ControllerUsuarios extends AbstractTableModel {
    
    private List lstLhloUsuarios;
    
    public void setList(List lstUsuarios) {
        this.lstLhloUsuarios = lstUsuarios;
    }
    
    public LhloUsuarios getBean(int rowIndex) {
        return (LhloUsuarios) lstLhloUsuarios.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return lstLhloUsuarios.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        LhloUsuarios usuarios = (LhloUsuarios) lstLhloUsuarios.get( rowIndex);
        if ( columnIndex == 0 ){
            return usuarios.getIdlhloUsuarios();
        } else if (columnIndex ==1) {
            return usuarios.getLhloNome();        
        } else if (columnIndex ==2) {
            return usuarios.getLhloApelido();
        } else if (columnIndex ==3) {
            return usuarios.getLhloCpf();
        }
        return "";
    }

    @Override
    public String getColumnName(int columnIndex) {
        if ( columnIndex == 0) {
            return "Código";
        } else if ( columnIndex == 1) {
            return "Nome";         
        } else if ( columnIndex == 2) {
            return "Apelido";
        } else if ( columnIndex == 3) {
            return "Cpf";
        } 
        return "";
    }
    
}
