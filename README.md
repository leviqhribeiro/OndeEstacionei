# OndeEstacionei
Repositório referente à atividade de Desenvolvimento de Plataformas Móveis

Aplicativo: Onde Estacionei



LEVI QUEIROZ DE HOLANDA RIBEIRO - 2317790



Fortaleza-CE
2026.1
1. Introdução
Durante o desenvolvimento desta atividade, a proposta foi criar um aplicativo mobile simples, funcional e útil para o dia a dia, utilizando os conhecimentos vistos na disciplina de Desenvolvimento para Plataformas Móveis.
Pensando em uma situação comum que muitas pessoas enfrentam (inclusive eu), surgiu a ideia de desenvolver o aplicativo “Onde Estacionei”, que tem como objetivo ajudar o usuário a lembrar onde deixou o carro estacionado. Muitas vezes, principalmente em locais grandes como shoppings, estacionamentos extensos, praias, centros comerciais ou eventos, é fácil esquecer o ponto exato onde o veículo foi deixado. A proposta do aplicativo é justamente resolver esse problema de forma rápida e prática.
O aplicativo foi desenvolvido para a plataforma Android, utilizando a linguagem Java no Android Studio, com uma interface simples e intuitiva. A ideia principal foi criar uma solução objetiva, fácil de usar e que entregasse valor real ao usuário.

2. Objetivo do Aplicativo
O objetivo principal do aplicativo Onde Estacionei é permitir que o usuário salve a localização atual do local onde estacionou seu carro e, posteriormente, possa abrir essa localização no Google Maps para retornar até o veículo com mais facilidade.
De forma resumida, o aplicativo realiza duas funções principais:
Salvar a localização atual do usuário no momento em que ele estaciona;
Abrir essa localização no mapa, permitindo que o usuário visualize ou trace rota até o local salvo.
Além disso, o aplicativo também exibe informações do local salvo de forma visual, mostrando o endereço e as coordenadas geográficas, o que aumenta a precisão e traz mais segurança caso a navegação pelo mapa falhe ou fique imprecisa.


3. Justificativa da Ideia
A escolha do aplicativo foi baseada em um problema real que é muito comum. Muitas pessoas já passaram pela situação de esquecer exatamente onde estacionaram o carro, especialmente em locais muito grandes ou quando passam muito tempo longe do veículo.
Por isso, a proposta do Onde Estacionei é oferecer uma solução simples, objetiva e útil. Em vez de criar um aplicativo complexo, a ideia foi desenvolver algo funcional, com uma proposta clara, intuitiva, que aproveitasse recursos importantes dos dispositivos móveis, como:
GPS / localização
permissões do sistema Android
integração com aplicativos externos (Google Maps)
interface gráfica mobile
Essa escolha também foi interessante para a atividade porque permitiu aplicar, na prática, conceitos importantes da disciplina, de forma acessível e compreensível.

4. Tecnologias Utilizadas
Para o desenvolvimento do aplicativo, foram utilizadas as seguintes tecnologias e ferramentas:
Android Studio como ambiente de desenvolvimento;
Java como linguagem de programação;
XML para construção da interface gráfica;
Google Maps (via Intent) para abrir a localização salva no aplicativo de mapas;
Serviços de localização do Android (LocationManager) para obter a posição do usuário;
Geocoder para converter latitude e longitude em um endereço mais legível.
Essas tecnologias foram escolhidas por serem compatíveis com o conteúdo estudado na disciplina e por permitirem o desenvolvimento de um aplicativo simples, porém funcional.

5. Descrição do Funcionamento do Aplicativo
O aplicativo foi pensado para ter uma experiência de uso bem direta e intuitiva.
Ao abrir a tela inicial, o usuário encontra uma interface limpa e de fácil compreensão. O layout foi desenvolvido com uma proposta visual inspirada em designs atuais, com foco em organização, legibilidade e boa apresentação.
Na tela principal, o usuário encontra:
O título do aplicativo;
Um espaço para visualizar a localização salva;
Um botão para salvar a localização atual;
Um botão para abrir a localização no mapa.
Fluxo de uso:
O usuário estaciona o carro;
Ele abre o aplicativo;
Clica no botão “Salvar localização”;
O app solicita a permissão de localização (caso ainda não tenha sido concedida);
O aplicativo captura a posição atual do dispositivo;
O sistema tenta transformar essa posição em um endereço mais legível;
A localização fica exibida na tela;
Quando o usuário quiser voltar ao carro, ele clica em “Abrir no Maps”;
O Google Maps é aberto com o ponto salvo.
Esse fluxo foi pensado para ser simples, rápido e útil, sem exigir muitos passos do usuário e ainda garantindo alternativa (Endereço completo com latitude e longitude) para caso haja problemas com internet ou mapa.

6. Funcionalidades Implementadas
Durante o desenvolvimento, as seguintes funcionalidades foram implementadas:
6.1 Salvamento da localização atual
O aplicativo consegue capturar a latitude e longitude do usuário por meio do GPS/localização do dispositivo.
6.2 Exibição da localização na tela
Após salvar a posição, o app mostra ao usuário o local salvo na própria interface. Além das coordenadas, o sistema também tenta exibir um endereço mais compreensível.
6.3 Abertura no Google Maps
Ao clicar no botão de mapa, o aplicativo abre o Google Maps diretamente no ponto salvo, facilitando a navegação até o carro.
6.4 Validação de uso
Foi implementada uma verificação para evitar que o usuário tente abrir o mapa antes de salvar a localização. Isso melhora a usabilidade e evita erros.
6.5 Interface aprimorada
O layout foi ajustado para ficar mais agradável visualmente, com uma aparência mais moderna, inspirada em interfaces minimalistas e elegantes.

7. Estrutura do Projeto
O projeto foi organizado de forma simples, considerando o nível da atividade e o foco em um aplicativo funcional.
Os principais arquivos utilizados foram:
MainActivity.java → responsável pela lógica principal do app;
activity_main.xml → responsável pelo layout da tela principal;
drawables XML → utilizados para personalizar o visual, como fundo, botões e cartões;
AndroidManifest.xml → responsável por declarar permissões e a activity principal.
Essa estrutura facilitou o entendimento do projeto e permitiu uma manutenção mais organizada durante os testes e ajustes.

8. Principais Desafios Encontrados
Durante o desenvolvimento, alguns desafios foram encontrados, o que também fez parte importante do aprendizado.
8.1 Permissões de localização
Foi necessário configurar corretamente as permissões de acesso à localização no Android, principalmente as permissões:
ACCESS_FINE_LOCATION
ACCESS_COARSE_LOCATION
Sem isso, o aplicativo não conseguia capturar a localização do usuário corretamente.
8.2 Diferença entre emulador e dispositivo real
Nos testes iniciais, foi percebido que o emulador do Android Studio nem sempre retorna a localização real do usuário. Em alguns momentos, ele mostrou localizações padrão, como Mountain View, na Califórnia (Sede do Google nos EUA). Isso mostrou a importância de testar também em um celular real. Então, foi realizado o teste real com um usuário, onde enviei o arquivo em APK, para instalação no Android. Ao instalar o aplicativo, o usuário já demonstrou satisfação sobre ele, dando um feedback positivo sobre o layout simples, bonito e intuitivo – resultado esperado por mim sobre o aplicativo. O usuário fez o teste real na rua e o aplicativo funcionou conforme o esperado, informando a localização exata e demonstrando a rota para retorno ao veículo.
8.3 Precisão do endereço
Nem sempre o GPS retorna exatamente o número da rua ou o ponto preciso. Por isso, além do endereço, também foi importante manter as coordenadas geográficas como apoio secundário ao usuário.
8.4 Ajustes de layout
Outro desafio foi deixar a interface com uma aparência mais agradável e organizada. Houve necessidade de ajustar alinhamento, espaçamento, legibilidade, cores e hierarquia visual dos elementos.
Esses desafios foram importantes porque ajudaram a entender melhor como funciona o desenvolvimento mobile na prática, além de mostrar que criar um app envolve tanto lógica quanto experiência do usuário (alterações feitas com base nos feedbacks dos usuários para melhoria.

9. Conclusão
O desenvolvimento do aplicativo Onde Estacionei foi uma experiência muito positiva, pois permitiu aplicar conhecimentos de programação mobile de forma prática, objetiva e funcional.
Mesmo sendo um aplicativo simples, ele resolve um problema real do dia a dia e utiliza recursos importantes da plataforma Android, como localização, permissões, interface gráfica e integração com mapas.
Além disso, o projeto mostrou que um bom aplicativo não precisa ser necessariamente complexo, mas sim útil, bem pensado e funcional, visando sanar a dor do usuário final. Durante o processo, também foi possível aprender com os erros, corrigir problemas de implementação e melhorar tanto a lógica quanto a aparência do aplicativo.
Por fim, conclui-se que a atividade foi importante para consolidar os conhecimentos da disciplina e demonstrar, na prática, como é possível transformar uma ideia simples em um aplicativo real para dispositivos móveis.

10. Considerações Finais
Como melhoria futura, o aplicativo poderia receber novas funcionalidades, como:
salvar mais de um local;
adicionar foto do local onde o carro foi estacionado;
criar lembretes;
mostrar mini mapa dentro do próprio app;
salvar histórico de estacionamentos;
permitir nomear o local (ex.: “vaga perto da entrada”).
Essas possibilidades mostram que o aplicativo tem potencial para evoluir e se tornar ainda mais completo.
