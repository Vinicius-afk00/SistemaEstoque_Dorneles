/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;


import entity.MovimentoItemEntity;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author u08538003160
 */
public class MovimentoItemModel extends AbstractTableModel{
    private List<MovimentoItemEntity> lista;
    
    /**
     * @return the lista
     */
    public List<MovimentoItemEntity> getLista() {
        return lista;
    }

    /**
     * @param lista the lista to set
     */
    public void setLista(List<MovimentoItemEntity> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        MovimentoItemEntity movi = lista.get(rowIndex);
        
        if (columnIndex == 0)
            return movi.getProduto().getDescricao();
        if (columnIndex == 1)
            return movi.getProduto().getMarca();
        if (columnIndex == 2)
            return movi.getProduto().getCategoria();
        if (columnIndex == 3)
            return movi.getQtd();
        if (columnIndex == 4)
            return movi.getValor();
        else
            return "";
        
    }
    
    public String getColumnName(int column){
        return switch(column){
            case 0 -> "produto";
            case 1 -> "Marca";    
            case 2 -> "Categoria";
            case 3 -> "Qtd.";
            case 4 -> "valor";
            default -> "";
        };
    }
}
