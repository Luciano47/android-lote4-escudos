package com.luciano.escudos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 4: mais 10 programas rodando no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static boolean contem(String texto, String... sinais) {
        String t = texto == null ? "" : texto.toLowerCase(Locale.ROOT);
        for (String s : sinais) if (t.contains(s)) return true;
        return false;
    }

    // 1) Suite de Seguranca: varios escudos juntos, com a Mosca
    public static boolean suiteSegura(int escudosAtivos, boolean moscaAtiva) {
        return escudosAtivos >= 5 && moscaAtiva;
    }

    // 2) Protecao Linux Militar
    public static boolean linuxRisco(String sinal) {
        return contem(sinal, "rootkit", "porta 23", "telnet", "login root",
                "processo oculto", "arquivo alterado", "shell reversa");
    }

    // 3) Vacina Injecao de Consulta: entrada maliciosa nao passa
    public static boolean injecaoBloqueada(String entrada) {
        return contem(entrada, "' or 1=1", "union select", "; drop", "--",
                "' or '1'='1", "xp_cmdshell");
    }

    // 4) Prevenir Bypass de Automacao: robo rapido sem humano nao passa
    public static boolean automacaoPermitida(boolean humanoConfirmado, int tentativasRapidas) {
        if (tentativasRapidas >= 10) return false;
        return humanoConfirmado;
    }

    // 5) UDBS Seguranca de Bancos de Dados
    public static boolean udbsSeguro(boolean criptografado, boolean backupFeito,
                                     boolean acessoMinimo) {
        return criptografado && backupFeito && acessoMinimo;
    }

    // 6) Fortaleza Docker: imagem oficial, sem root, sem porta publica
    public static boolean dockerSeguro(boolean hashOficialConfere, boolean rodaComoRoot,
                                       boolean portaPublica) {
        return hashOficialConfere && !rodaComoRoot && !portaPublica;
    }

    // 7) Fortaleza em Bancos de Dados: chave fora do banco
    public static boolean fortalezaBancoSeguro(boolean criptografado, boolean hashConfere,
                                               boolean chaveForaDoBanco) {
        return criptografado && hashConfere && chaveForaDoBanco;
    }

    // 8) Organizador de Abas
    public static boolean precisaOrganizar(int abasAbertas, int duplicadas) {
        return abasAbertas > 20 || duplicadas >= 3;
    }

    // 9) Planilha Controle Bancario: alerta ao passar do limite
    public static boolean gastoAlerta(double gasto, double limite) {
        return limite > 0 && gasto > limite;
    }

    // 10) Monitor Corpo Humano: alerta de sinal fora da faixa (nao e diagnostico)
    public static boolean corpoAlerta(int batimentosPorMinuto) {
        return batimentosPorMinuto > 0
                && (batimentosPorMinuto < 50 || batimentosPorMinuto > 120);
    }

    public static String[] programas() {
        return new String[]{
            "1. Suite de Seguranca","2. Protecao Linux Militar",
            "3. Vacina Injecao de Consulta","4. Prevenir Bypass de Automacao",
            "5. UDBS Bancos de Dados","6. Fortaleza Docker",
            "7. Fortaleza em Bancos de Dados","8. Organizador de Abas",
            "9. Planilha Controle Bancario","10. Monitor Corpo Humano",
            "Mosca Imune sempre ativa"};
    }

    public static String demonstracao() {
        StringBuilder b = new StringBuilder();
        for (String p : programas()) b.append(p).append("\n");
        b.append("\nSuite segura? ").append(suiteSegura(6, true));
        b.append("\nLinux em risco? ").append(linuxRisco("shell reversa detectada"));
        b.append("\nInjecao bloqueada? ").append(injecaoBloqueada("' OR 1=1 --"));
        b.append("\nRobo sem humano passa? ").append(automacaoPermitida(false, 3));
        b.append("\nDocker como root seguro? ").append(dockerSeguro(true, true, false));
        return b.toString();
    }
}
