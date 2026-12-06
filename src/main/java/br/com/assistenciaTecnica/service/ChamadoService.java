package br.com.assistenciaTecnica.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.com.assistenciaTecnica.model.Chamado;
import br.com.assistenciaTecnica.model.Usuario;

public class ChamadoService {
    private List<Chamado> chamados = new ArrayList<>();

    public ChamadoService() {
    }

    public void adicionarChamado(Chamado chamado){
        chamados.add(chamado);        
    }

    public Chamado buscarPorId(int id) {
        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                return chamado;
            }
        }
        return null;
    }

    public void removerChamado(int id) {
        chamados.removeIf(chamado -> chamado.getId() == id);
    }

    public List<Chamado> listarChamados() {
        return chamados;
    }

    public void atualizarChamado(Chamado chamado) {
        for (Chamado c : chamados) {
            if (c.getId() == chamado.getId()) {
                chamados.set(chamados.indexOf(c), chamado);
                break;
            }
        }
    }

    public boolean assumirChamado(int id, Usuario tecnico) {
        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                if (chamado.getStatus().equals("Aberto")) {
                    chamado.setTecnico(tecnico);
                    chamado.setStatus("Em andamento");
                    return true;
                }
            }
        }
        return false;
    }

    public boolean alterarStatus(int id, String novoStatus) {
        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                chamado.setStatus(novoStatus);
                return true;
            }
        }

        return false;
    }

    public boolean encerrarChamado(int id) {
        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                chamado.setStatus("Encerrado");
                chamado.setDataEncerramento(LocalDate.now());
                return true;
            }
        }

        return false;
    }

}