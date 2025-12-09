Quanto a classe CalculoIMC:
Dentre os erros descobertos o primeiro já é um grande e fundamental, o nome dde um dos principais métodos. Chamar de 
calcular peso uma função que, na realidade, calcula o IMC é no mínimo cômico.
As condicionais para classifação também exibem erros estruturais graves com redundâncias entre as condicionais.
Há de ressaltar também na função programaIMC a presença de dois Scanners, o que é desnecessário e ainda dificulta os 
testes já que cria uma barreira para fazer simulações de comportamento de usuários visto que criar um Mock se torna 
algo complicado nessas condições.
Outro ponto grave é a falta de validação nos números de entrada, sendo possível passar números negativos ou que 
simplesmente não façam sentido com um ser humano em idade alguma, como 10 gramas e 1000 metros de altura.