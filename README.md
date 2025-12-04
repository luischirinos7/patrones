Patrones implementados
1. Singleton (Creacional)

Se utiliza para crear una única instancia global de configuración del sistema.
Archivo: SingletonConfig.java

2. Strategy (Comportamental)

Permite cambiar dinámicamente el comportamiento de una operación matemática (suma o resta) sin modificar el código principal.
Archivos: Strategy.java, SumaStrategy.java, RestaStrategy.java

3. Adapter (Estructural)

Hace compatible un reproductor WAV con una interfaz de reproductor MP3, permitiendo usar una clase con una interfaz diferente a la esperada.
Archivos: AdapterAudio.java, MP3Player.java, WAVPlayer.java

Qué muestra el programa?

1. Carga la configuración única del sistema (Singleton).

2. Ejecuta dos estrategias de operaciones: suma y resta (Strategy).

3. Reproduce un archivo WAV usando la interfaz de MP3 (Adapter).
