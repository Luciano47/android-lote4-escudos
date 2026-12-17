import com.luciano.escudos.Escudos;
public class Testar100 {
    static int ok=0,total=0;
    static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
    public static void main(String[] a){
        // 1 Suite 10
        c(Escudos.suiteSegura(5,true));
        c(Escudos.suiteSegura(10,true));
        c(!Escudos.suiteSegura(4,true));
        c(!Escudos.suiteSegura(10,false));
        c(!Escudos.suiteSegura(0,true));
        c(!Escudos.suiteSegura(0,false));
        c(Escudos.suiteSegura(6,true));
        c(!Escudos.suiteSegura(1,true));
        c(Escudos.suiteSegura(100,true));
        c(!Escudos.suiteSegura(5,false));
        // 2 Linux 10
        c(Escudos.linuxRisco("rootkit encontrado"));
        c(Escudos.linuxRisco("porta 23 aberta"));
        c(Escudos.linuxRisco("telnet ativo"));
        c(Escudos.linuxRisco("login root direto"));
        c(Escudos.linuxRisco("processo oculto"));
        c(Escudos.linuxRisco("arquivo alterado"));
        c(Escudos.linuxRisco("shell reversa"));
        c(!Escudos.linuxRisco("sistema atualizado"));
        c(!Escudos.linuxRisco("login do usuario ok"));
        c(!Escudos.linuxRisco(""));
        // 3 Injecao 10
        c(Escudos.injecaoBloqueada("' OR 1=1"));
        c(Escudos.injecaoBloqueada("1 UNION SELECT senha"));
        c(Escudos.injecaoBloqueada("x; DROP TABLE usuarios"));
        c(Escudos.injecaoBloqueada("admin'--"));
        c(Escudos.injecaoBloqueada("' OR '1'='1"));
        c(Escudos.injecaoBloqueada("xp_cmdshell"));
        c(!Escudos.injecaoBloqueada("Luciano"));
        c(!Escudos.injecaoBloqueada("consulta normal"));
        c(!Escudos.injecaoBloqueada(""));
        c(!Escudos.injecaoBloqueada(null));
        // 4 Bypass 10
        c(Escudos.automacaoPermitida(true,0));
        c(Escudos.automacaoPermitida(true,9));
        c(!Escudos.automacaoPermitida(true,10));
        c(!Escudos.automacaoPermitida(false,0));
        c(!Escudos.automacaoPermitida(false,5));
        c(!Escudos.automacaoPermitida(false,100));
        c(Escudos.automacaoPermitida(true,1));
        c(!Escudos.automacaoPermitida(true,50));
        c(!Escudos.automacaoPermitida(false,9));
        c(Escudos.automacaoPermitida(true,3));
        // 5 UDBS 10
        c(Escudos.udbsSeguro(true,true,true));
        c(!Escudos.udbsSeguro(false,true,true));
        c(!Escudos.udbsSeguro(true,false,true));
        c(!Escudos.udbsSeguro(true,true,false));
        c(!Escudos.udbsSeguro(false,false,false));
        c(Escudos.udbsSeguro(true,true,true)==true);
        c(!Escudos.udbsSeguro(false,false,true));
        c(!Escudos.udbsSeguro(false,true,false));
        c(!Escudos.udbsSeguro(true,false,false));
        c(Escudos.sha256("udbs").length()==64);
        // 6 Docker 10
        c(Escudos.dockerSeguro(true,false,false));
        c(!Escudos.dockerSeguro(false,false,false));
        c(!Escudos.dockerSeguro(true,true,false));
        c(!Escudos.dockerSeguro(true,false,true));
        c(!Escudos.dockerSeguro(false,true,true));
        c(Escudos.dockerSeguro(true,false,false)==true);
        c(!Escudos.dockerSeguro(false,true,false));
        c(!Escudos.dockerSeguro(false,false,true));
        c(!Escudos.dockerSeguro(true,true,true));
        Escudos.Mosca m=new Escudos.Mosca("imagem");
        c(m.integro("imagem") && !m.integro("imagem mexida"));
        // 7 Fortaleza banco 10
        c(Escudos.fortalezaBancoSeguro(true,true,true));
        c(!Escudos.fortalezaBancoSeguro(false,true,true));
        c(!Escudos.fortalezaBancoSeguro(true,false,true));
        c(!Escudos.fortalezaBancoSeguro(true,true,false));
        c(!Escudos.fortalezaBancoSeguro(false,false,false));
        c(Escudos.fortalezaBancoSeguro(true,true,true)==true);
        c(!Escudos.fortalezaBancoSeguro(false,false,true));
        c(!Escudos.fortalezaBancoSeguro(false,true,false));
        c(!Escudos.fortalezaBancoSeguro(true,false,false));
        c(m.ovoArmadilha("imagem mexida") && m.anomalias()==1);
        // 8 Abas 10
        c(Escudos.precisaOrganizar(21,0));
        c(Escudos.precisaOrganizar(50,0));
        c(Escudos.precisaOrganizar(5,3));
        c(Escudos.precisaOrganizar(5,10));
        c(!Escudos.precisaOrganizar(20,2));
        c(!Escudos.precisaOrganizar(5,0));
        c(!Escudos.precisaOrganizar(0,0));
        c(Escudos.precisaOrganizar(100,5));
        c(!Escudos.precisaOrganizar(10,1));
        c(Escudos.precisaOrganizar(21,3));
        // 9 Planilha 10
        c(Escudos.gastoAlerta(1500,1000));
        c(!Escudos.gastoAlerta(500,1000));
        c(!Escudos.gastoAlerta(1000,1000));
        c(Escudos.gastoAlerta(1000.01,1000));
        c(!Escudos.gastoAlerta(0,1000));
        c(!Escudos.gastoAlerta(500,0));
        c(Escudos.gastoAlerta(200,100));
        c(!Escudos.gastoAlerta(99,100));
        c(Escudos.gastoAlerta(10000,3000));
        c(!Escudos.gastoAlerta(3000,3000));
        // 10 Corpo 10
        c(Escudos.corpoAlerta(40));
        c(Escudos.corpoAlerta(49));
        c(Escudos.corpoAlerta(121));
        c(Escudos.corpoAlerta(160));
        c(!Escudos.corpoAlerta(50));
        c(!Escudos.corpoAlerta(72));
        c(!Escudos.corpoAlerta(120));
        c(!Escudos.corpoAlerta(0));
        c(!Escudos.corpoAlerta(90));
        c(Escudos.programas().length==11);
        System.out.println(ok+"/"+total);
        if(ok!=100||total!=100) System.exit(1);
    }
}
