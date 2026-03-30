package br.com.alura.screenmatch.Main;

import br.com.alura.screenmatch.model.*;
import br.com.alura.screenmatch.repository.SerieRepository;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConverteDados converteDados = new ConverteDados();

    private final String ENDERECO = "http://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=bc117fb9";
    private final String SEASON = "&Season=";
    private List<DadosSerie> dadosSeries = new ArrayList<>();


    private SerieRepository repositorio;

    public Principal(SerieRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void exibeMenu() {

        var opcao = -1;
        while (opcao != 0) {

            var menu = """
                    1 - Buscar série
                    2 - Buscar episódios
                    3 - Listar series buscadas;
                    
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    buscarSerieWeb();
                    break;
                case 2:
                    buscarEpsodioPorSerie();
                    break;
                case 3:
                    listarSeriesBuscadas();
                case 0:
                    System.out.println("saindo...");
                    break;
                default:
                    System.out.println("Opção invalida");
                    break;
            }
        }

        /*
        System.out.println("Digite o nome da serie desejada: ");
        var nomeDaSerie = scanner.nextLine();
        var json = consumoAPI.obterDados(ENDERECO + nomeDaSerie.replace(" ", "+") + API_KEY);

        DadosSerie dadosSerie = converteDados.obterDados(json, DadosSerie.class);
        System.out.println(dadosSerie);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i <= dadosSerie.totalSeasons(); i++) {
            json = consumoAPI.obterDados(ENDERECO +
                    nomeDaSerie.replace(" ", "+") +
                    SEASON + i +
                    API_KEY);
            DadosTemporada dadosTemporadas = converteDados.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporadas);
        }
        temporadas.forEach(System.out::println);

        temporadas.forEach(t -> t.episodes()
                .forEach(e -> System.out.println(e.epTitle())));


        List<DadosEpisodio> dadosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodes().stream())
                .collect(Collectors.toList());

        System.out.println("\nTOP 5 EPISODIOS!\n");

        dadosEpisodios.stream()
                .filter(e -> !e.epRating().equalsIgnoreCase("N/A"))
                .sorted(Comparator.comparing(DadosEpisodio::epRating).reversed())
                .limit(5)
                .forEach(System.out::println);


        List<Episodio> episodio = temporadas.stream()
                .flatMap(t -> t.episodes().stream()
                        .map(d -> new Episodio(t.season(), d))
                ).collect(Collectors.toList());


        episodio.forEach(System.out::println);

        System.out.println("Qual episodio você gostaria de encontrar a temporada?");

        var trechoTitulo = scanner.nextLine();

        Optional<Episodio> epBuscado = episodio.stream()
                .filter(e -> e.getTitle().toUpperCase().contains(trechoTitulo.toUpperCase()))
                .findFirst();

        if (epBuscado.isPresent()) {
            System.out.println("Episodio Encontrado\n Temporada: " + epBuscado.get().getSeason());
        } else {
            System.out.println("Não encontrado!");
        }

        System.out.println("informe um ano para ver os opsodios");
        var ano = scanner.nextInt();
        scanner.nextLine();

        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate dataBusca = LocalDate.of(ano, 1, 1);

        episodio.stream().filter(e -> e.getReleased() != null && e.getReleased().isAfter(dataBusca))
                .forEach(e -> System.out.println(
                        "Temporada: " + e.getSeason() +
                                "\nEpsodio: " + e.getTitle() +
                                "\nData lançamento" + e.getReleased().format(df)
                ));

        Map<Integer, Double> avaliacoesTemporadas = episodio.stream()
                .filter(f -> f.getRating() > 0.0)
                .collect(Collectors.groupingBy(Episodio::getSeason,
                Collectors.averagingDouble(Episodio::getRating)));

        System.out.println(avaliacoesTemporadas);

        DoubleSummaryStatistics est = episodio.stream()
                .filter(e -> e.getRating() > 0.0)
                .collect(Collectors.summarizingDouble(Episodio::getRating));

        System.out.println(est.getAverage());

        */

    }

    private void listarSeriesBuscadas() {
        List<Serie> series = repositorio.findAll();
     //   series = dadosSeries.stream()
     //                  .map(d -> new Serie(d))
     //                          .collect(Collectors.toList());


        series.stream()
                .sorted(Comparator.comparing(Serie::getGenero))
                .forEach(System.out::println);
    }


    private void buscarSerieWeb() {
        DadosSerie dados = getDadosSerie();
        Serie serie = new Serie(dados);
        dadosSeries.add(dados);
        repositorio.save(serie);
        System.out.println(dados);
    }

    private DadosSerie getDadosSerie() {
        System.out.println("Digite o nome da serie desejada: ");
        var nomeDaSerie = scanner.nextLine();
        var json = consumoAPI.obterDados(ENDERECO + nomeDaSerie.replace(" ", "+") + API_KEY);

        DadosSerie dadosSerie = converteDados.obterDados(json, DadosSerie.class);
        return dadosSerie;
    }

    private void buscarEpsodioPorSerie() {

        DadosSerie dadosSerie = getDadosSerie();
        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i <= dadosSerie.totalSeasons(); i++) {
            var json = consumoAPI.obterDados(ENDERECO +
                    dadosSerie.title().replace(" ", "+") +
                    SEASON + i +
                    API_KEY);
            DadosTemporada dadosTemporadas = converteDados.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporadas);
        }
        temporadas.forEach(System.out::println);
    }


}
