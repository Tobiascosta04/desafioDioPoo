import collections.Curso;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("Java Básico");
        curso1.setDescricao("Aprenda os fundamentos do Java");
        curso1.setCargaHoraria(10);

        Curso curso2 = new Curso();
        curso2.setTitulo("POO em Java");
        curso2.setDescricao("Entenda Abstração, Herança, Encapsulamento e Polimorfismo");
        curso2.setCargaHoraria(8);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Carreira Dev");
        mentoria1.setDescricao("Dicas de carreira e aprendizado contínuo");
        mentoria1.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Treinamento intensivo em Java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria1);

        Dev devTobias = new Dev();
        devTobias.setNome("Tobias Lima");
        devTobias.inscreverBootcamp(bootcamp);

        System.out.println("Conteúdos Inscritos de Tobias: " + devTobias.getConteudosInscritos());
        devTobias.progredir();
        System.out.println("Conteúdos Concluídos de Tobias: " + devTobias.getConteudosConcluidos());
        System.out.println("XP Total: " + devTobias.calcularTotalXp());
    }
}