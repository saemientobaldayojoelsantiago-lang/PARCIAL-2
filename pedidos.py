from abc import ABC, abstractmethod

class UnidadEntrega(ABC):
    def __init__(self, transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo):
        self.transporte = transporte
        self.nombreOperador = nombreOperador
        self.capacidadCarga = capacidadCarga
        self.zona = zona
        self.pedido = pedido
        self.tiempo = tiempo

    @abstractmethod
    def mostrarInfo(self):
        pass

    @abstractmethod
    def realizarEntrega(self):
        pass


class Operable(ABC):
    @abstractmethod
    def iniciarOperacion(self):
        pass

    @abstractmethod
    def finalizarOperacion(self):
        pass


class Bicicleta(UnidadEntrega, Operable):
    def __init__(self, transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo, electrica):
        super().__init__(transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo)
        self.electrica = electrica

    def mostrarInfo(self):
        print(f"Informacion del pedido:")
        print(f"Transporte: {self.transporte} ({self.electrica})")
        print(f"Operador: {self.nombreOperador}")
        print(f"Capacidad: {self.capacidadCarga} kg")
        print(f"Pedido: {self.pedido}")

    def realizarEntrega(self):
        print(f"Iniciando entrega de {self.pedido} en zona: {self.zona}")

    def iniciarOperacion(self):
        print(f"Pedido en camino... tiempo estimado: {self.tiempo} minutos")

    def finalizarOperacion(self):
        print("Pedido entregado con exito")


class Motocicleta(UnidadEntrega, Operable):
    def __init__(self, transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo, marca):
        super().__init__(transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo)
        self.marca = marca

    def mostrarInfo(self):
        print(f"Informacion del pedido:")
        print(f"Transporte: {self.transporte} ({self.marca})")
        print(f"Operador: {self.nombreOperador}")
        print(f"Capacidad: {self.capacidadCarga} kg")
        print(f"Pedido: {self.pedido}")

    def realizarEntrega(self):
        print(f"Iniciando entrega de {self.pedido} en zona: {self.zona}")

    def iniciarOperacion(self):
        print(f"Pedido en camino... tiempo estimado: {self.tiempo} minutos")

    def finalizarOperacion(self):
        print("Pedido entregado con exito")


class Dron(UnidadEntrega, Operable):
    def __init__(self, transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo, tipoVuelo):
        super().__init__(transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo)
        self.tipoVuelo = tipoVuelo

    def mostrarInfo(self):
        print(f"Informacion del pedido:")
        print(f"Transporte: {self.transporte} ({self.tipoVuelo})")
        print(f"Operador: {self.nombreOperador}")
        print(f"Capacidad: {self.capacidadCarga} kg")
        print(f"Pedido: {self.pedido}")

    def realizarEntrega(self):
        print(f"Iniciando entrega de {self.pedido} en zona: {self.zona}")

    def iniciarOperacion(self):
        print(f"Pedido en camino... tiempo estimado: {self.tiempo} minutos")

    def finalizarOperacion(self):
        print("Pedido entregado con exito")


transportes = [
    Bicicleta("Bicicleta", "Juan", 80, "Calle 7a #13-A", "Armario", 300, "electrica"),
    Motocicleta("Motocicleta", "Ana", 150, "Carrera 10 #20-30", "Televisor", 120, "Yamaha"),
    Dron("Dron", "Carlos", 20, " Norte de Bogota", "Medicamentos", 30, "automatico")
]

for t in transportes:
    t.mostrarInfo()
    t.realizarEntrega()
    t.iniciarOperacion()
    t.finalizarOperacion()
   
