package ui;

import model.Armazenador;
import model.Figura;
import model.TiposPrimitivos;
import save.LoadJson;
import save.SaveJson;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * TiposPrimitivos - constantes com os tipos de primitivos
 *
 * @author Julio
 * @version 20260803
 */
public class Gui extends JFrame {
    TiposPrimitivos tipo = TiposPrimitivos.NENHUM;

    // mensagens
    private JLabel msg = new JLabel("Msg: ");
    private JButton jbPonto = new JButton("Ponto");
    private JButton jbReta = new JButton("Reta");
    private JButton jbCirculo = new JButton("Círculo");
    private JButton jbTriangulo = new JButton("Triângulo");
    private JButton jbRetangulo = new JButton("Retângulo");
    private JButton jbLimpaTela = new JButton("Limpar Tela");
    private JButton jbEscolherCor = new JButton("Escolher Cor");
    private JButton jbSalvar = new JButton("Salvar");
    private JButton jbImportar = new JButton("Importar");
    private JLabel jlRedesenhar = new JLabel("Redesenhar:  ");
    private JLabel jlEspessura = new JLabel("Espessura");
    private JSlider jsEspessura = new JSlider(2, 10, 5);
    private JComboBox<TiposPrimitivos> jcbRedesenhar = new JComboBox<>(TiposPrimitivos.values());
    private JToggleButton jbEspelhar = new JToggleButton("Espelhamento", false);

    // barra de menu
    private JToolBar barraComandos = new JToolBar();

    // ED - guarda todas as figuras desenhadas
    private Armazenador armazenador = new Armazenador();

    // Painel de desenho
    private PainelDesenho areaDesenho = new PainelDesenho(msg, tipo, armazenador);

    /**
     * Gui - define janela de largura e altura
     *
     * @param larg int largura da janela
     * @param alt int altura da janela
     */
    public Gui(int larg, int alt) {
        /**
         * Definicoes de janela
         */
        super("Testa Primitivos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(larg, alt);
        setVisible(true);

        // Adicionando os componentes
        barraComandos.add(jbPonto);
        barraComandos.add(jbReta);
        barraComandos.add(jbCirculo);
        barraComandos.add(jbTriangulo);
        barraComandos.add(jbRetangulo);
        barraComandos.add(jbLimpaTela);
        barraComandos.add(jbEscolherCor);
        barraComandos.add(jbEspelhar);
        barraComandos.add(jbSalvar);
        barraComandos.add(jbImportar);

        barraComandos.add((Box.createHorizontalGlue()));

        barraComandos.add(jlEspessura);
        barraComandos.add(jsEspessura);
        barraComandos.add(Box.createHorizontalStrut(20));
        jsEspessura.setPreferredSize(new Dimension(120, 20));
        jsEspessura.setMaximumSize(new Dimension(120, 20));

        barraComandos.add(jlRedesenhar);
        barraComandos.add(jcbRedesenhar);
        jcbRedesenhar.setPreferredSize(new Dimension(220, 20));
        jcbRedesenhar.setMaximumSize(new Dimension(220, 20));

        add(barraComandos, BorderLayout.NORTH);
        add(areaDesenho, BorderLayout.CENTER);
        add(msg, BorderLayout.SOUTH);

        Eventos eventos = new Eventos();
        jbPonto.addActionListener(eventos);
        jbReta.addActionListener(eventos);
        jbCirculo.addActionListener(eventos);
        jbTriangulo.addActionListener(eventos);
        jbRetangulo.addActionListener(eventos);
        jbLimpaTela.addActionListener(eventos);
        jcbRedesenhar.addActionListener(eventos);
        jbEscolherCor.addActionListener(eventos);
        jbSalvar.addActionListener(eventos);
        jbImportar.addActionListener(eventos);
        jbEspelhar.addActionListener(eventos);

        jsEspessura.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                areaDesenho.setEspessura(jsEspessura.getValue());
            }
        });
    }

    /**
     * Salva o estado atual do desenho em uma nova versão JSON sem sobrescrever
     * arquivos anteriores. O nome gerado é informado na barra de mensagens.
     */
    private void salvarDesenho() {
        try {
            Path caminho = SaveJson.salvarNovaVersao(
                    armazenador,
                    areaDesenho.getWidth(),
                    areaDesenho.getHeight()
            );

            msg.setText("Msg: desenho salvo em " + caminho.getFileName());
        }
        catch (IOException e) {
            msg.setText("Msg: erro ao salvar desenho");
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível salvar o desenho.",
                    "Erro ao salvar",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Abre um seletor de arquivos JSON, carrega o desenho escolhido e substitui
     * o conteúdo atual do armazenador pelas figuras importadas. Após a importação,
     * todas as figuras carregadas são redesenhadas na área de desenho.
     */
    private void importarDesenho() {
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Importar desenho JSON");
        seletor.setFileFilter(new FileNameExtensionFilter("Arquivos JSON (*.json)", "json"));

        int resultado = seletor.showOpenDialog(this);

        if (resultado != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            Armazenador importado = LoadJson.carregarDesenho(
                    seletor.getSelectedFile().toPath(),
                    areaDesenho.getWidth(),
                    areaDesenho.getHeight()
            );

            armazenador.limparED();

            for (Figura figura : importado.getPorTipo(TiposPrimitivos.TODOS)) {
                armazenador.add(figura);
            }

            areaDesenho.redesenhar(
                    armazenador.getPorTipo(TiposPrimitivos.TODOS)
            );

            msg.setText("Msg: desenho importado de " + seletor.getSelectedFile().getName());
        }
        catch (IOException | IllegalArgumentException e) {
            msg.setText("Msg: erro ao importar desenho");
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível importar o arquivo selecionado.",
                    "Erro ao importar",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Eventos - implementa os eventos da interface ActionListener
     *
     */
    private class Eventos implements ActionListener{

        /**
         * actionPerformed - executa evento do ActionListener
         *
         * @param event A parameter
         */
        public void actionPerformed(ActionEvent event) {

            areaDesenho.setEspessura(jsEspessura.getValue());

            if (event.getSource() == jbSalvar){
                salvarDesenho();
                return;
            }
            if (event.getSource() == jbImportar){
                importarDesenho();
                return;
            }
            if (event.getSource() == jbPonto){
                tipo = TiposPrimitivos.PONTO;
            }
            if (event.getSource() == jbReta){
                tipo = TiposPrimitivos.RETA;
            }
            if (event.getSource() == jbCirculo){
                tipo = TiposPrimitivos.CIRCULO;
            }
            if (event.getSource() == jbTriangulo){
                tipo = TiposPrimitivos.TRIANGULO;
            }
            if (event.getSource() == jbRetangulo){
                tipo = TiposPrimitivos.RETANGULO;
            }
            if (event.getSource() == jbLimpaTela){
                areaDesenho.limparTela();
            }
            if (event.getSource() == jcbRedesenhar){
                tipo = (TiposPrimitivos)jcbRedesenhar.getSelectedItem();
                ArrayList<Figura> figurasRedesenhar = armazenador.getPorTipo(tipo);
                areaDesenho.redesenhar(figurasRedesenhar);
            }
            if (event.getSource() == jbEscolherCor){
                areaDesenho.setCor(JColorChooser.showDialog(areaDesenho, "Select a Color", Color.WHITE));
            }
            if(event.getSource() == jbEspelhar){
                if(jbEspelhar.isSelected()){
                    areaDesenho.iniciarEspelhamento();
                }
                else{
                    areaDesenho.cancelarEspelhamento();
                }
            }
            if (tipo == TiposPrimitivos.PONTO) {
                // Enviando a Forma a ser desenhada e a cor da linha
                areaDesenho.setTipo( tipo );
            }
            if (tipo == TiposPrimitivos.RETA) {
                // Enviando a Forma a ser desenhada e a cor da linha
                areaDesenho.setTipo( tipo );
            }
            if (tipo == TiposPrimitivos.CIRCULO) {
                // Enviando a Forma a ser desenhada e a cor da linha
                areaDesenho.setTipo( tipo );
            }
            if (tipo == TiposPrimitivos.TRIANGULO) {
                // Enviando a Forma a ser desenhada e a cor da linha
                areaDesenho.setTipo( tipo );
            }
            if (tipo == TiposPrimitivos.RETANGULO) {
                // Enviando a Forma a ser desenhada e a cor da linha
                areaDesenho.setTipo( tipo );
            }
        }
    }
}