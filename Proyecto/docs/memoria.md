# Memoria del Proyecto

| | |
| --- | --- |
| **Curso** | DAM 2 |
| **Grupo** | Grupo 2 |
| **Integrantes** | María Dolores Barba <br> Alba Durán <br> Santiago González <br> Jorge Espejo |
| **Módulo / profesor** | PI/DII - Willman Acosta Lugo |
| **Sprint** | Sprint 1 (24/09/2026 – 02/10/2026) <br> Sprint 2 (03/10/2026 - 9/11/2026)|
| **Repositorios** | <https://github.com/SantiagoGonzalez12/Tempomedic> <br> <https://github.com/SantiagoGonzalez12/Tempomedic-Interfaz> |
| **Tablero** | <https://github.com/users/SantiagoGonzalez12/projects/6> |

## DECLARACIÓN DE AUTORÍA Y ORIGINALIDAD

Los integrantes del Grupo 2 del 2º curso de Desarrollo de Aplicaciones Multiplataforma (María Dolores Barba, Alba Durán, Santiago González y Jorge Espejo), declaramos que el presente documento y el prototipo de software que lo acompaña son trabajo original del equipo, elaborado específicamente para el módulo de Proyecto Intermodular (PI/DII) bajo la tutela de Willman Acosta Lugo.

Todo el contenido tomado de fuentes externas (documentación técnica, artículos, estudios, código de ejemplo de terceros) está debidamente citado en el apartado de Referencias, siguiendo el formato *IEEE*. El equipo es consciente de que el plagio no es profesional y de que cualquier uso no declarado de trabajo ajeno constituye una falta grave.

## RESUMEN EJECUTIVO

Tempomedic es una aplicación pensada para resolver dos problemas cotidianos en la gestión de la salud personal: el olvido de tomas de medicación y la dificultad para organizar citas médicas. Según la encuesta propia realizada a 66 personas, el 73% olvida alguna vez su medicación y solo un 15% usa ya una aplicación dedicada a este fin, lo que confirma tanto la necesidad como la oportunidad.

La solución reúne en un único sitio el registro de medicamentos con su pauta de tomas, avisos configurables por notificación y/o alarma, un panel diario ("Hoy") que combina las tomas pendientes y las próximas citas, y una agenda de consultas médicas. El diseño presta especial atención a la accesibilidad (tamaños de texto ajustables, iconos siempre acompañados de texto) y a la privacidad (bloqueo por PIN, consentimiento explícito para datos de salud), dos aspectos que la encuesta señaló como prioritarios para el 95% y el 70% de los encuestados respectivamente, muchos de ellos mayores de 46 años.

Este primer sprint (*Sprint 1: Ideación y Prototipado Base*) se centra en el diseño del prototipo de la interfaz gráfica. El prototipo cubre las cinco vistas principales de la aplicación (acceso, Hoy, Medicamentos, Citas y Ajustes). El trabajo se ha organizado con metodología Scrum, documentado en GitHub mediante issues, tablero y entregas por sprint.

## PALABRAS CLAVE

Java - Swing - NetBeans Matisse - MVC - salud digital - Health - recordatorios de medicación - gestión de citas médicas - accesibilidad - privacidad - Scrum - healthcare - medication-reminder

## ÍNDICE

- [1. INTRODUCCIÓN](#1-introducción)
  - [1.1. Contexto del proyecto](#11-contexto-del-proyecto)
  - [1.2. Problema o necesidad detectada](#12-problema-o-necesidad-detectada)
  - [1.3. Propuesta de solución](#13-propuesta-de-solución)
  - [1.4. Objetivos del proyecto](#14-objetivos-del-proyecto)
    - [1.4.1. Objetivo general](#141-objetivo-general)
    - [1.4.2. Objetivos específicos](#142-objetivos-específicos)
  - [1.5. Alcance del proyecto](#15-alcance-del-proyecto)
  - [1.6. Limitaciones y exclusiones](#16-limitaciones-y-exclusiones)
  - [1.7. Estructura de la memoria](#17-estructura-de-la-memoria)
- [2. ANÁLISIS DEL CONTEXTO Y VIABILIDAD](#2-análisis-del-contexto-y-viabilidad)
  - [2.1. Sector profesional y perfil de usuarios](#21-sector-profesional-y-perfil-de-usuarios)
  - [2.2. Análisis de la necesidad](#22-análisis-de-la-necesidad)
  - [2.3. Estudio de soluciones existentes](#23-estudio-de-soluciones-existentes)
  - [2.4. Partes interesadas](#24-partes-interesadas)
  - [2.5. Estudio de viabilidad técnica](#25-estudio-de-viabilidad-técnica)
  - [2.6. Estudio de viabilidad económica](#26-estudio-de-viabilidad-económica)
  - [2.7. Estudio de viabilidad legal y normativa](#27-estudio-de-viabilidad-legal-y-normativa)
    - [2.7.1. Protección de datos personales](#271-protección-de-datos-personales)
    - [2.7.2. Propiedad intelectual y licencias](#272-propiedad-intelectual-y-licencias)
    - [2.7.3. Accesibilidad y otros requisitos aplicables](#273-accesibilidad-y-otros-requisitos-aplicables)
  - [2.8. Análisis de riesgos inicial](#28-análisis-de-riesgos-inicial)
- [3. PLANIFICACIÓN Y GESTIÓN DEL PROYECTO](#3-planificación-y-gestión-del-proyecto)
  - [3.1. Metodología de desarrollo empleada](#31-metodología-de-desarrollo-empleada)
  - [3.2. Organización del equipo y reparto de responsabilidades](#32-organización-del-equipo-y-reparto-de-responsabilidades)
  - [3.3. Roles del proyecto](#33-roles-del-proyecto)
  - [3.4. Plan de trabajo](#34-plan-de-trabajo)
  - [3.5. Cronograma e hitos](#35-cronograma-e-hitos)
  - [3.6. Estimación de recursos](#36-estimación-de-recursos)
  - [3.7. Presupuesto estimado](#37-presupuesto-estimado)
  - [3.8. Gestión de riesgos](#38-gestión-de-riesgos)
  - [3.9. Herramientas de comunicación, coordinación y seguimiento](#39-herramientas-de-comunicación-coordinación-y-seguimiento)
  - [3.10. Gestión de versiones y repositorio de código](#310-gestión-de-versiones-y-repositorio-de-código)
- [4. ANÁLISIS DE REQUISITOS](#4-análisis-de-requisitos)
  - [4.1. Identificación de usuarios y perfiles](#41-identificación-de-usuarios-y-perfiles)
  - [4.2. Requisitos funcionales](#42-requisitos-funcionales)
  - [4.3. Requisitos no funcionales](#43-requisitos-no-funcionales)
  - [4.4. Reglas de negocio](#44-reglas-de-negocio)
  - [4.5. Casos de uso o historias de usuario](#45-casos-de-uso-o-historias-de-usuario)
  - [4.6. Priorización de requisitos](#46-priorización-de-requisitos)
  - [4.7. Matriz de trazabilidad de requisitos](#47-matriz-de-trazabilidad-de-requisitos)
- [5. DISEÑO DE LA SOLUCIÓN](#5-diseño-de-la-solución)
  - [5.1. Visión general de la arquitectura](#51-visión-general-de-la-arquitectura)
  - [5.2. Arquitectura software](#52-arquitectura-software)
    - [5.2.1. Patrón arquitectónico utilizado](#521-patrón-arquitectónico-utilizado)
    - [5.2.2. Componentes y módulos](#522-componentes-y-módulos)
    - [5.2.3. Comunicación entre componentes](#523-comunicación-entre-componentes)
  - [5.3. Diseño de la base de datos](#53-diseño-de-la-base-de-datos)
    - [5.3.1. Modelo conceptual](#531-modelo-conceptual)
    - [5.3.2. Modelo lógico](#532-modelo-lógico)
    - [5.3.3. Modelo físico](#533-modelo-físico)
    - [5.3.4. Diccionario de datos](#534-diccionario-de-datos)
  - [5.4. Diseño de la interfaz de usuario](#54-diseño-de-la-interfaz-de-usuario)
    - [5.4.1. Principios de usabilidad y accesibilidad](#541-principios-de-usabilidad-y-accesibilidad)
    - [5.4.2. Mapa de navegación](#542-mapa-de-navegación)
    - [5.4.3. Wireframes o prototipos](#543-wireframes-o-prototipos)
    - [5.4.4. Diseño visual final](#544-diseño-visual-final)
  - [5.5. Diseño de seguridad](#55-diseño-de-seguridad)
    - [5.5.1. Autenticación y autorización](#551-autenticación-y-autorización)
    - [5.5.2. Protección de datos](#552-protección-de-datos)
    - [5.5.3. Gestión de errores y validaciones](#553-gestión-de-errores-y-validaciones)
  - [5.6. Diseño de integraciones y s externas](#56-diseño-de-integraciones-y-s-externas)
- [6. DESARROLLO E IMPLEMENTACIÓN](#6-desarrollo-e-implementación)
  - [6.1. Tecnologías, lenguajes y frameworks utilizados](#61-tecnologías-lenguajes-y-frameworks-utilizados)
  - [6.6. Implementación de la interfaz de usuario](#66-implementación-de-la-interfaz-de-usuario)
- [REFERENCIAS](#referencias)

## 1. INTRODUCCIÓN

### 1.1. Contexto del proyecto

Hoy en día, la transformación digital ha cambiado radicalmente la forma en que gestionamos nuestra vida diaria a través de los dispositivos móviles. Dentro de este proceso, la salud digital se ha consolidado como una de las áreas de mayor expansión, respondiendo a una demanda creciente de herramientas que faciliten el cuidado personal.

Sin embargo, a pesar de este avance, las personas siguen encontrando serias dificultades para mantener una correcta adherencia a sus tratamientos y organizar sus consultas médicas, lo que evidencia la necesidad de soluciones tecnológicas más integrales y eficientes.

Como respuesta a este escenario, se presenta **Tempomedic**: una aplicación móvil orientada a la gestión personal de la salud que unifica en una sola plataforma dos funciones esenciales:

- **Reserva y gestión centralizada de citas médicas.**
- **Módulo de control de medicación con alertas automáticas.**

### 1.2. Problema o necesidad detectada

En el día a día del cuidado de la salud, las personas se encuentran principalmente con dos problemas:

- **Olvidos con la medicación:** Muchas personas se preguntan continuamente *"¿A qué hora me tocaba la pastilla?"* y terminan olvidando tomarla. Esto es peligroso para la salud, tanto para quienes toman un tratamiento puntual (como un antibiótico durante una semana) como para pacientes mayores o crónicos que tienen que tomar varias medicinas al día
- **Dificultades para pedir cita médica:** Conseguir una cita con el médico, ya sea por internet o en persona, suele ser un proceso lento y desesperante para la mayoría de los usuarios

Estas problemáticas se confirmaron a través de una **recolección de datos primarios mediante una encuesta**. A partir de las preguntas realizadas a los usuarios, analizamos directamente sus necesidades reales y de uso diario. En base a estas evidencias y a las carencias detectadas, diseñamos y desarrollamos nuestra aplicación: **Tempomedic**

### 1.3. Propuesta de solución

Para dar respuesta a los problemas identificados en el estudio de mercado, nace **Tempomedic**: una solución tecnológica integral diseñada para centralizar la gestión de la salud personal en una única plataforma móvil intuitiva y accesible.

La propuesta aborda las necesidades del usuario estructurándose en dos módulos principales:

- **Módulo de Gestión y Recordatorios de Medicamentos:**
  - **Configuración personalizada:** El usuario puede registrar el nombre del fármaco, la dosis exacta y la frecuencia de toma de forma sencilla.
  - **Sistema de alertas offline:** La aplicación programa notificaciones automáticas en el dispositivo que se ejecutan de manera precisa, sin necesidad de contar con conexión a Internet activa
  - **Control de seguimiento diario:** Incluye una pantalla principal interactiva donde el paciente puede marcar el estado de cada toma en tiempo real (como *"Tomada"*, *"Posponer"* u *"Omitida"*)

- **Módulo de Agenda y Citas Médicas:**
  - **Centralización de consultas:** Ofrece una agenda organizada para registrar, consultar y gestionar las próximas citas médicas, evitando la pérdida de fechas o la dispersión de información en papeles
  - **Control de especialidades y centros:** Permite asociar cada cita a su correspondiente especialidad médica y centro hospitalario para un control exhaustivo del historial de consultas

### 1.4. Objetivos del proyecto

#### 1.4.1. Objetivo general

  Desarrollar Tempomedic, una aplicación de gestión de salud personal que ayude a los usuarios a no olvidar sus tomas de medicación ni sus citas médicas, mediante recordatorios personalizables y una interfaz sencilla, accesible y respetuosa con la privacidad de los datos de salud.

#### 1.4.2. Objetivos específicos

  Aunque el proyecto tiene muy claro dónde quiere llegar, la realidad se marca aunque sea en los pequeños detalles. Hoy en día existen muchas aplicaciones que se limitan a cumplir sus función, pero lo que realmente distinguirá a esta es su facilidad de uso y su capacidad para no dejar a nadie fuera.

Tempomedic nace para recordar y acompañar a personas de cualquier edad, aunque pone la mirada en un grupo fundamental, los mayores. Ellos son la población más expuesta a los cambios de los últimos tiempo; no crecieron rodeados de pantallas y han tenido que adaptarse, paso a paso, tanto a las transformaciones tecnológicas como a los avances médicos.

Por eso, la app queda exenta de cualquier complicación. Se apuesta por una navegación sencilla y a una disposición de ayuda necesitada.

### 1.5. Alcance del proyecto

Para definir el alcance de la app, lo ideal es estructurarla en tres fases que vayan progresivamente para tenerla muy clara desde el principio.

- Primera fase: recopilar la información de los usuarios. Una vez completado, desarrollar un programa de recordatorios de medicación con notificaciones, alarmas o registros de tomas. Posibilidad de asociarlo a aplicaciones nativas del móvil como Apple Calendar o Google.
- Segunda fase: fidelizar a los usuarios sin complicar en exceso la tecnología. Aquí se incluye el control de inventario de pastillas para avisar cuando toque ir a la farmacia, la opción de gestionar perfiles de familiares dependientes, el guardado de fotos de recetas o informes médicos y la generación de un PDF con el historial de tomas para enseñárselo al médico (opcional).
- Tercera fase: se intentará conectar la app con bases de datos oficiales de medicamentos para buscar la medicina y detectar interacciones entre ellos. Poder integrar S con clínicas para reservar citas desde la app y añadir seguimiento de la medicación.

Los medicamentos tienen que estar protegidos legalmente por la normativa RGPD.

### 1.6. Limitaciones y exclusiones

El desarrollo de la aplicación no solo define las funciones que se van a construir, sino también aquellas que quedan fuera de la app para evitar costes innecesarios, problemas de tiempo o riesgos en la entrega.

Las limitaciones son los problemas técnicos con los que nace la app. La principal dificultad es la dependencia de los avisos del propio teléfono, los sistemas operativos a veces bloquean o retrasan las notificaciones para ahorrar batería, por lo que la app debe pedir permisos especiales al usuario. Otra limitación clave es que toda la información se guarda únicamente en el móvil durante esta primera versión, si el usuario pierde o cambia de teléfono, perderá su historial a menos que haga una copia de seguridad manual. Además, la precisión de las citas dependerá al 100% de que el usuario escriba bien las fechas y lugares, ya que la app no se conecta en tiempo real con la agenda del médico.

Las exclusiones son las funciones que quedan expresamente fuera de la app desde el primer día. La aplicación no ofrecerá diagnósticos, consejos de salud ni recetas de ningún tipo. Tampoco se conectará con los sistemas informáticos de la sanidad pública ni con historiales médicos oficiales. Queda excluida la posibilidad de comprar medicinas a domicilio, gestionar urgencias médicas o conectarse con aparatos físicos como pastilleros inteligentes.

Para que la app funcione de forma ágil y ordenada en Java, el código se organiza separando la pantalla de la lógica interna. La pantalla solo se encarga de mostrar la información y recoger lo que toca el usuario, como pulsar "Tomar pastilla". Por detrás, un módulo invisible procesa esa orden, guarda el dato en la memoria del teléfono y le pide al sistema operativo que reeprograme o cancele la próxima alarma, sin que la aplicación tenga que estar abierta todo el tiempo.

El interior de la app en Java se compone de cuatro elementos principales:

**El Medicamento:** guarda la ficha del tratamiento (nombre de la medicina, cantidad que hay que tomar y cada cuántas horas). Se encarga de calcular automáticamente las fechas y horas de las futuras tomas.

**La Toma:** es el registro de una alarma concreta. Guarda el día, la hora exacta, y si la pastilla se ha marcado como tomada, posponer u omitida.

**La Cita Médica:** guarda la información de la consulta (médico, fecha, hora y lugar) y se encarga de preparar los datos para pasárselos al calendario del teléfono (Google Calendar) cuando el usuario quiera guardarla allí (futura idea).

**El Gestor de Avisos:** Es la pieza que habla directamente con el móvil para poner las alarmas a sonar a la hora exacta, y tiene la función vital de volver a activar todos los recordatorios si el usuario apaga o reinicia el teléfono.

### 1.7. Estructura de la memoria

En primer lugar hay que hablar del alcance del proyecto:

- Objetivo general: desarrollar una aplicación móvil para la gestión personal de tratamientos médicos y recordatorios de citas.
- Objetivos específicos: reducir el olvido de las tomas, centralizar la agenda de consultas y garantizar la privacidad del usuario mediante almacenamiento local.

Módulos y funcionalidades:

- Módulo de medicación: registro de tratamientos, programación de alarmas/notificaciones y marcar el cumplimiento.
- Módulo de citas: agenda manual de consultas y sincronización con el calendario nativo.
- Módulo de persistencia local: almacenamiento seguro en el dispositivo.

En segundo lugar, limitaciones del sistema:

- Gestión en segundo plano: optimización de la dependencia del sistema operativo.
- Persistencia y Backup: ausencia de sincronización en la nube, la pérdida del dispositivo implica la pérdida del historial.
- Entrada de datos: la exactitud de los mismos depende totalmente del registro manual introducido por el usuario.

En tercer lugar, exclusiones del proyecto que están fuera de su alcance:

- Asistencia médica: no se proporciona diagnóstico ni asesoramiento
- Integración externa: sin conexión a historial clínico oficiales, S de salud pública.
- Hardware y comercio: sin soporte para un pastillero inteligente ni gestión de compra/envío de medicamentos.
- Urgencias: no incluye botones de pánico ni protocolos de emergencia médica.

## 2. ANÁLISIS DEL CONTEXTO Y VIABILIDAD

### 2.1. Sector profesional y perfil de usuarios

#### 2.1.1 ¿En qué consiste?

La aplicación se encuadra en el sector de las tecnologías de la información aplicadas a la salud, un área estratégica del mercado del software orientada a la digitalización, gestión y optimización de los servicios sanitarios y el autocuidado del paciente.

El entorno productivo en el que operará la solución es un ecosistema híbrido que abarca:

- **El ámbito del autocuidado y la salud personal:** Soluciones dirigidas a capacitar al paciente en el control diario de su plan terapéutico
- **El ámbito del seguimiento y asistencia sanitaria:** Sistemas de programación, control de agenda y seguimiento de citas con profesionales médicos o centros de salud.

### Clasificación y definición de perfiles de usuario

1. **Perfil Paciente, Usuario Final (Perfil Principal):**

- **Descripción:** Personas que requieren llevar un control riguroso de su calendario de citas médicas y el horario de toma de sus medicamentos (por ejemplo, pacientes crónicos, personas en tratamientos temporales o adultos mayores).
- **Rol en el sistema:** Crear y gestionar recordatorios de medicación, visualizar la agenda de citas, marcar tomas como realizadas y consultar historiales/estadísticas de adherencia al tratamiento.

2. **Perfil Cuidador, Familiar (Perfil Secundario):**

- **Descripción:** Familiares o tutores legales a cargo de la supervisión de la salud de un tercero (por ejemplo, hijos al cuidado de padres mayores o tutores de personas dependientes).
- **Rol en el sistema:** Consultar o administrar de forma delegada la agenda de citas y recibir alertas en caso de omisión o incumplimiento en las tomas de medicamentos.

  ### 2.2.1. ¿Qué deben hacer y aportar?

#### 2.2.1.2. Caracterización del sector

El ámbito en el que se enmarca **Tempomedic** forma parte del sector de la **Salud Digital (*eHealth / mHealth*)**, una de las áreas tecnológicas con mayor crecimiento e impacto en el bienestar de las personas. La digitalización de la salud ha dejado de ser una simple opción moderna para convertirse en una necesidad básica que garantiza el cuidado de los pacientes, el seguimiento continuado de los tratamientos 
Para comprender a fondo el entorno en el que operará la aplicación, sus tendencias y las formas de trabajo del sector, se ha analizado la información procedente de indicadores oficiales de la Comisión Europea, las estrategias del Ministerio de Sanidad y diversos informes de la sanidad pública:

1. **Ámbito de actividad y modelo de atención:** El sector está cambiando el modelo tradicional, basado casi exclusivamente en ir en persona al centro médico, por un sistema mixto de salud digital. Este nuevo enfoque se centra en dar herramientas al propio paciente para que pueda gestionar su salud desde casa, ya sea para tratamientos diarios de por vida o para medicaciones temporales.
2. **Brecha digital y perfil de la población:** A pesar de que la tecnología está al alcance de la mayoría, el sector se enfrenta a una brecha digital evidente. Los informes europeos sobre economía y sociedad digital señalan que, aunque España cuenta con excelentes infraestructuras de salud digital, gran parte de las personas que toman medicación de forma continua (adultos mayores de 46 años) no tienen competencias digitales avanzadas. Esto coincide punto por punto con los resultados de la encuesta propia realizada a 66 personas para este proyecto, donde el 70% supera los 46 años y un 29% admite que le cuesta entender las aplicaciones si los iconos no llevan un texto explicativo a su lado.
3. **Seguridad, normas y funcionamiento sin internet:** Las aplicaciones de este sector deben diseñarse garantizando la privacidad desde el primer minuto. Además, debido a que los teléfonos móviles modernos restringen las aplicaciones en segundo plano para ahorrar batería, el sistema de avisos y alarmas debe ser capaz de sonar por sí solo de forma local y autónoma, sin depender de si el usuario tiene o no conexión a internet en ese momento.

  -----------
  ### 2.2.2 Aportación documental
##### 2.2.2.1. Tabla descriptiva del sector de la Salud Digital y características organizativas

| Dimensión / Parámetro | Descripción y Situación Actual en el Sector | Impacto y Requisito Operativo para Tempomedic |
| :--- | :--- | :--- |
| **Ámbito de Actividad** | Salud Digital (*eHealth* / *mHealth*), centrada en el autocuidado, la adherencia terapéutica y la gestión personal de consultas en atención primaria y especializada. | Centralización de tratamientos y citas en un único dashboard diario ("Hoy"), eliminando la dispersión de datos. |
| **Estructura Organizativa de Partida** | Procesos tradicionales basados en agendas en papel, pastilleros físicos y recordatorios manuales con elevada tasa de olvidos. | Digitalización estructurada de pautas de tomas y alertas automáticas locales sin requerir conexión a internet. |
| **Tendencias de Digitalización** | Crecimiento exponencial del uso de aplicaciones móviles de salud. | Adopción de un flujo continuo de notificaciones/alarmas y preparación del sistema para exportación a calendarios.|
| **Brecha Digital y Demografía** | El sector atiende a una población mayoritaria de más de 46 años con competencias digitales básicas o limitadas. | Exigencia estricta de usabilidad (botones amplios, fuentes escalables y contraste). |
| **Seguridad y Normativa** | Alta exigencia de privacidad por parte del usuario (95% en encuesta). | Arquitectura *Privacy by Design*: almacenamiento 100% local en el dispositivo, PIN opcional de desbloqueo y consentimiento expreso|
| **Interoperabilidad y Autonomía** | Restricciones de ahorro de batería de los SO  y falta de flexibilidad en agendas sanitarias tradicionales | Ejecución autónoma de alarmas locales en el cliente y prevención de cancelación de avisos en segundo plano |
-----

#### 2.2.3. Segmentación de perfiles de usuario (User Personas)

A partir de los datos recopilados en la encuesta propia realizada a 66 usuarios y del análisis de competencias digitales del sector público y socio-sanitario, se han definido tres arquetipos o *User Personas* representativos. 

#### 2.2.3.1. Fichas de Buyer Persona / User Persona

##### Ficha 1: Carmen Ruiz – Paciente Mayor / Crónica Polimedicada (User Persona Principal)
* **Rol laboral / Ocupación:** Jubilada (68 años) / Paciente con hipertensión y diabetes tipo 2.
* **Competencias digitales previas:** **Básicas / Limitadas.** Usuario funcional de *smartphone* para WhatsApp y llamadas. Presenta dificultades ante menús anidados, fuentes pequeñas e iconos abstractos sin texto
* **Entorno de uso habitual:** **Dispositivo móvil (*Smartphone*)** personal en el entorno del hogar.
* **Objetivos principales al utilizar el sistema:**
  * Confirmar con un solo clic sus 4 tomas diarias de medicación evitando descuidos mediante avisos sonoros fiables

  * Consultar rápidamente la fecha y hora de sus próximas revisiones médicas en el centro de salud sin perderse por la app
* **Condicionantes UI/UX (DII / Swing):** Ajuste de texto "Muy grande", botones amplios con contraste visual elevado (≥ 4.5:1), ausencia de gestos complejos y texto explicativo en todos los iconos


##### Ficha 2: Javier Martínez – Cuidador Familiar / Perfil Ocupado (User Persona Secundario)
* **Rol laboral / Ocupación:** Responsable Administrativo (48 años) / Familiar a cargo de la gestión médica de su madre dependiente
* **Competencias digitales previas:** **Intermedias / Avanzadas.** Habituado al uso diario de herramientas ofimáticas, correo y gestión multitarea en ordenador
* **Entorno de uso habitual:** **Entorno mixto:** **Terminal de escritorio (PC)** durante su jornada laboral y **dispositivo móvil** fuera de la oficina.
* **Objetivos principales al utilizar el sistema:**
  * Organizar las citas médicas de su familiar sin interferir en su jornada laboral y reprogramar pautas complejas rápidamente
  * Operar la herramienta con máxima agilidad desde el ordenador mediante el teclado
* **Condicionantes UI/UX (DII / Swing):** Panel de navegación lateral en versión de escritorio, tabulación asistida completa con foco visible (`Tab`, `Enter`, `Esc`), atajos de teclado y formularios bien estructurados.

##### Ficha 3: Elena Gómez – Tratamiento Temporal / Perfil Joven (User Persona Terciario)
* **Rol laboral / Ocupación:** Estudiante universitaria / Empleada júnior (24 años) / Tratamiento de antibióticos por 10 días
* **Competencias digitales previas:** **Nativas / Muy Altas.** Manejo fluido de aplicaciones móviles y entornos digitales complejos
* **Entorno de uso habitual:** **Dispositivo móvil (*Smartphone*)** en movilidad (universidad, transporte, trabajo).
* **Objetivos principales al utilizar el sistema:**
  * Dar de alta un tratamiento puntual "cada 8 horas" en menos de un minuto
  * Recibir notificaciones discretas que no interrumpan su actividad laboral o académica
  * Archivar o eliminar la pauta al terminar los 10 días sin dejar rastro de datos residuales
* **Condicionantes UI/UX (DII / Swing):** Formularios de alta rápida, estética visual moderna (*FlatLaf*), notificaciones nativas silenciosas y flujo directo para marcar tomas



### 2.2. Análisis de la necesidad

#### 2.2.1 ¿En qué consiste?

Tras la consultas y análisis de las necesidades del proyecto, hay que verificar si esos problemas son en verdad problemas reales. Se debe de justificar el tiempo en el que se invierte para poder solucionar las necesidad y no carecer de ellas.

#### 2.2.2 ¿Qué deben hacer y aportar?

#### 2.2.2.1 Diagnóstico de la situación de partida (As-Is)

En la actualidad la gestión cotidiana de los tratamientos farmacológicos y el control de las citas médicas se realiza, en su mayoría, mediante métodos tradicionales y poco estructurados:

**Control de la medicación:** los usuarios suelen confiar en su propia memoria, anotaciones manuscritas en los envases o recordatorios impresos. Esta falta de automatización dificulta el cumplimiento puntual de las tomas.

**Gestión de consultas y documentación:** los justificantes, recetas e informes médicos se conservan en papel o en distintos soportes físicos, lo que facilita su pérdida y complica llevar un seguimiento claro de cara a las siguientes revisiones

**Control de existencias(stock):** el recuento del inventario de medicamentos se realiza de forma visual e intuitiva, lo que provoca que el usuario descubra la falta de dosis cuando ya se ha agotado el tratamiento.

#### 2.2.2.2 Problemas y consecuencias identificadas

Este modelo de gestión manual genera incidencias recurrentes que afectan al bienestar del paciente y a la organización diaria:

**Olvidos y confusiones en las dosis:** la incertidumbre sobre si una toma se ha realizado previamente ocasiona omitir dosis necesarias o repetirlas de forma errónea, lo que compromete la efectividad del tratamiento.

**Barreras de uso en aplicaciones móviles:** las alternativas digitales actuales suelen presentar interfaces complejas, fuentes pequeñas, publicidad contextual o la necesidad constante de contar con conexión a Internet para operar.

**Pérdida de citas e historial clínico fragmentado:** las distracciones u olvidos derivan en inasistencias a consultas de seguimiento. Además, resulta difícil para el paciente presentar un registro detallado de su cumplimiento cuando acude a la revisión médica.

**Preocupación por la privacidad:** el manejo de información relativa a la salud genera reticencia si el usuario no cuenta con la certeza de que sus datos personales permanecen bajo su estricto control y protección.

#### 2.2.2.3 Propuesta de valor y situación deseada (To-Be)

Tempomedic unifica la gestión personal de la salud en una única aplicación móvil accesible, intuitiva y capaz de funcionar de manera autónoma sin conexión a Internet:

- Alertas de medicación y control del stock restante
- Agenda de citas médicas y archivo de imágenes de recetas
- Interfaz accesible (texto extensible y etiquetas asociadas)
- Almacenamiento local protegido mediante PIN

Con estas 4 propuesta se quiere conseguir:

- Registro instantáneo de la toma: Tomada / Pospuesta / Omitida
- Generación de informe en PDF para la consulta médica

#### 2.2.2.4 Aportación documetal

**Literatura de lo investigado**

- Organización Mundial de la Salud: la OMS dicta que más del 50% de los pacientes con problemas de salud crónica no se toman la medicación como es debido y, del 75% los psiquiátricos, provocando así que los síntomas se agraven y tengan un coste más elevado para el paciente. La preocupación de los sanitarios no es solo esa, sino que a algunos pacientes, las medicinas le provocan daño evitando que se las tomen. Por esto último, la OMS ha determinado que la Medicación sin daño es el tema del tercer reto mundial por la seguridad del paciente.

- Quironsalud: señala que las varias organizaciones sanitarias detectan varios errores en los pacientes a la hora de la toma de la medicación, según el estudio, oscilan entre el 20% y el 60% de los que originaron daños de salud en el paciente. Piensan que la causa de esto es el desconocimiento. Para apaciguar estos datos, el Instituto para el Uso Seguro de los Medicamentos ha lanzado una campaña de concienciación e información.


**Diagrama de conceptual de flujo**

![Diagrama de Flujo](img/DF%20TempoMedic_%20PI.png)

**Listado justificado de necesidades funcionales y operativas**

##### Necesidades funionales

* **NF-01: Gestión parametrizable de pautas medicamentosas**
  * El software debe permitir la alta, edición, consulta y baja (CRUD) de esquemas de medicación complejos, soportando múltiples unidades de dosis (mg, ml, comprimidos), frecuencias dinámicas (cada X horas, días alternos, pautas puntuales) y rangos de duración determinados o crónicos.
    
  * Cada tratamiento médico posee características únicas. Un registro parametrizable previene la confusión de dosis o frecuencias, mitigando directamente el margen de error del 20% al 60% en la administración de fármacos reportado por organizaciones sanitarias. Una encuesta realizada por NPR-Truven Health Analytics confirma que al menos un tercio de las personas ha dejado de tomar alguna vez un medicamento recetado.

* **NF-02: Sistema de alertas sonoras y notificaciones programadas**
  * El módulo central de avisos debe calcular e instanciar eventos de alerta con alta precisión temporal en el dispositivo, enviando notificaciones emergentes o alarmas sonoras al cumplirse la hora programada de la toma.
    
  * La encuesta reveló que el 73% de los usuarios sufre olvidos en su medicación. Automatizar el disparo de las alertas ataca la causa principal del incumplimiento terapéutico detectado en el estudio de mercado, dicho en la página 28 de la "Dispensación, adherencia y uso adecuado del tratamiento".

* **NF-03: Dashboard centralizado de control diario ("Vista Hoy")**
  * ELl sistema debe consolidar en una única interfaz gráfica de entrada las tomas de medicación planificadas para las 24 horas en curso junto a las citas médicas programadas para la misma jornada.
  * Responde a la necesidad de no dispersar la información en múltiples aplicaciones o soportes de papel. Reduce el esfuerzo cognitivo del usuario al presentar el estado de su salud diaria en un solo vistazo al iniciar la app.

* **NF-04: Agenda y seguimiento de citas con personal sanitario**
  * El software debe proveer un módulo de calendario para el registro explícito de consultas médicas, indexando datos clave como especialista, centro de salud o de atención primaria, fecha, hora y notas adicionales.
  * Evita la inasistencia a revisiones de seguimiento y la pérdida de citas médicas, resolviendo la falta de organización de historiales de consulta detectada en el diagnóstico inicial.

* **NF-05: Registro de estados de adherencia (Auditoría de tomas)**
  * El usuario debe poder interactuar de forma inmediata con cada alerta activa para marcar la toma bajo tres estados posibles: *Tomada*, *Posponer* (reprogramación automática) u *Omitida*.
  * Permite llevar una trazabilidad exacta del tratamiento. Este registro histórico es clave para que el paciente pueda demostrar su nivel real de cumplimiento ante el médico especialista.

##### Necesidades operativas

* **NO-01: Autonomía de ejecución en cliente sin dependencia de red (*Offline-First*)**
  * La aplicación y su motor de programación de alarmas deben ser 100% funcionales localmente, garantizando la ejecución de avisos sin requerir conectividad activa a Internet ni servidores externos.
    
  * Garantiza que las alertas de salud vitales se activen con puntualidad sin importar si el usuario se encuentra en zonas sin cobertura, en transporte subterráneo o con el terminal en modo avión.

* **NO-02: Privacidad desde el diseño (*Privacy by Design*) y almacenamiento local**
  * La información médica del usuario debe persistirse exclusivamente dentro del almacenamiento local del dispositivo. Opcionalmente, el acceso a la aplicación debe protegerse mediante una capa de autenticación por PIN de 4 dígitos.
    
  * El 95% de los encuestados exige privacidad estricta sobre sus datos de salud. Al no transmitir datos personales a servidores de terceros, el software garantiza el cumplimiento estricto del RGPD en la gestión de datos sensibles de categoría especial.

* **NO-03: Arquitectura modular desacoplada (Patrón MVC)**
  * El diseño del software debe estructurarse mediante el patrón Modelo-Vista-Controlador (MVC), separando de forma estricta la representación visual (Java Swing/Matisse), la lógica de negocio (gestión de tomas y tiempos) y la capa de persistencia.
    
  * Mantiene un consumo mínimo de recursos de CPU y memoria RAM en el dispositivo, garantizando mantenibilidad del código, escalabilidad a futuras fases del proyecto y pruebas unitarias aisladas.

* **NO-04: Adaptabilidad visual e inclusión accesibles (UI/UX Inclusiva)**
  * La interfaz de usuario debe ofrecer opciones de personalización de escala tipográfica (Normal, Grande, Muy Grande), contrastes cromáticos legibles y la presencia obligatoria de texto explicativo junto a todo icono o acción gráfica.
    
  * En la encuesta propia, el 70% de los usuarios supera los 46 años y un 29% manifiesta dificultad para interpretar aplicaciones con simbología abstracta sin texto. Asegura el acceso universal sin brecha digital.

### 2.3. Estudio de soluciones existentes

#### 2.3.1. ¿En qué consiste?

El estudio de soluciones existentes consiste en un análisis comparativo de mercado (*benchmarking*) exhaustivo sobre las alternativas digitales disponibles para la gestión de tratamientos farmacológicos y citas de salud. Su propósito fundamental es identificar los vacíos funcionales, los problemas de usabilidad, las barreras de coste y las vulnerabilidades de privacidad presentes en las soluciones actuales, justificando de manera fundamentada la ventaja competitiva y el valor diferencial que aporta Tempomedic dentro del sector.

#### 2.3.2. Identificación de software competidor y contexto de mercado

Se ha realizado una búsqueda de las aplicaciones más representativas en las tiendas oficiales de software y plataformas de salud:

- **MedControl:** Funciona como un asistente de salud personal y pastillero virtual. Permite crear alarmas personalizadas para medicamentos, llevar un control de inventario y organizar recordatorios para citas médicas, diario de tensión arterial y seguimiento de síntomas.
- **Recordatorio de Medicamentos 2:** Centrada en la adherencia al tratamiento. Ofrece recordatorios altamente configurables (cada X horas, días específicos), alertas de stock escaso de pastillas, envío de reportes por correo al médico y agenda de recordatorios para citas.
- **CareClinic:** Plataforma integral de salud. Registra síntomas, mediciones, estado de ánimo y nutrición. Incluye recordatorios personalizables de medicación/citas y admite la gestión de múltiples perfiles (hijos, adultos mayores).
- **Biva:** Diseñada para pacientes y cuidadores. Registra condiciones médicas y tratamientos con recordatorios. Integra servicios de recarga de medicamentos y reserva de citas médicas.
- **DayMedy:** Aplicación de telemedicina con consultas en línea, gestión de prescripciones digitales y programación de citas. Tras la consulta, el usuario recibe la receta en la app y configura recordatorios de medicación.
- **Medical Reminder:** Enfocada en la simplicidad y la privacidad local sin conexión a internet. Ofrece recordatorios para medicamentos y citas con un diseño de texto grande para adultos mayores y generación de informes de salud en PDF.
- **Otras aplicaciones del sector:** Soluciones institucionales y corporativas como **IMQ** (aseguradora), **MyCarePlan**, **PineApp** y **MedGemak**, que ofrecen funcionalidades parciales o totales de gestión de citas, historial clínico y alarmas.

##### Noticias y tendencias recientes del sector

- **Éxito de las tarjetas sanitarias virtuales:** En la Comunidad de Madrid, la Tarjeta Sanitaria Virtual (TSV) ha registrado cerca de 57 millones de accesos en 2025 (+43,5%), consolidando servicios como recordatorios de citas de atención primaria (más de 5 millones de notificaciones) y alertas de dispensación en farmacias.
- **Integración de IA en portales de pacientes:** Oracle Health ha lanzado un portal con IA que ofrece resúmenes de salud y recordatorios automáticos en lenguaje sencillo para mejorar la adherencia.
- **Nuevos modelos de negocio:** Startups como **Assort Health** han captado inversión para unificar programación de citas, medicación y pagos con IA. **Amazon** ha desplegado un agente de IA para salud enfocado en citas y recetas.
- **Investigación universitaria:** Investigadores de la Universidad Miguel Hernández (UMH) de Elche han desarrollado software especializado para que pacientes con inmunodeficiencias autogestionen citas y tratamientos mediante recordatorios personalizados.

##### Aportaciones de la literatura científica

- **Diabetes Mellitus Tipo 2:** Metaanálisis de 2025 demuestran un efecto altamente positivo de las apps móviles en la adherencia a la medicación y el control glucémico.
- **Intervenciones mHealth en enfermedades crónicas:** Revisiones sistemáticas en el *Journal of Medical Systems* (2025) confirman que los recordatorios digitales incrementan significativamente el cumplimiento del tratamiento.
- **Enfermedad Renal Crónica y Oncología:** Estudios de 2025 ratifican que los sistemas de recordatorio reducen las omisiones involuntarias de dosis en tratamientos de alta complejidad.

#### 2.3.3. Análisis comparativo (Coste, usabilidad, plataforma y limitaciones)

1. **MedControl (Android):**
   - *Coste:* Gratuito con publicidad integrada (opción de pago para eliminar anuncios).
   - *Curva de aprendizaje y usabilidad:* Curva media-baja. Interfaz recargada de banners publicitarios que distraen a usuarios senior.
   - *Multiplataforma:* Exclusivo para Android.
   - *Limitaciones:* No diferencia técnicamente entre una notificación estándar y una alarma sonora continuada; el sistema en segundo plano falla con frecuencia por ahorro de batería.

2. **Recordatorio de Medicamentos 2 (iOS):**
   - *Coste:* Freemium con compras dentro de la app.
   - *Curva de aprendizaje y usabilidad:* Curva media. La configuración de pautas es completa pero compleja de navegar para personas con poca destreza digital.
   - *Multiplataforma:* Exclusivo para iOS.
   - *Limitaciones:* Exclusión del mercado de usuarios Android. Carece de opciones avanzadas de accesibilidad de texto.

3. **CareClinic (iOS / Android / Web):**
   - *Coste:* Modelo de suscripción mensual/anual de coste elevado.
   - *Curva de aprendizaje y usabilidad:* Curva alta. Múltiples menús y formularios complejos orientados a usuarios avanzados.
   - *Multiplataforma:* Excelente (iOS, Android y cliente Web).
   - *Limitaciones:* Requiere conexión obligatoria a la nube y registro de cuenta, comprometiendo la privacidad local de datos de salud.

4. **Biva (Android):**
   - *Coste:* Gratuito con servicios de farmacia adheridos.
   - *Curva de aprendizaje y usabilidad:* Curva media. Orientada a la relación paciente-cuidador.
   - *Multiplataforma:* Limitado a Android.
   - *Limitaciones:* Fuerte dependencia de conexión a servidores externos y falta de distinción en el tipo de aviso sonoro.

5. **DayMedy (iOS / Android):**
   - *Coste:* Modelo de negocio basado en cobro por teleconsulta.
   - *Curva de aprendizaje y usabilidad:* Curva alta. Centrada en videollamadas médicas más que en la gestión diaria del paciente.
   - *Multiplataforma:* iOS y Android.
   - *Limitaciones:* Inoperativa sin conexión a internet y sin adaptabilidad para usuarios con discapacidad visual.

6. **Medical Reminder (Android / iOS):**
   - *Coste:* Gratuito y sin anuncios.
   - *Curva de aprendizaje y usabilidad:* Curva muy baja. Diseño con fuentes grandes y pocos pasos.
   - *Multiplataforma:* Android e iOS.
   - *Limitaciones:* Herramienta excesivamente rígida; no unifica el calendario de citas médicas con la medicación en una única vista diaria.

#### 2.3.4. Aportación documental

##### 2.3.4.1. Matriz comparativa

| Característica | MedControl | Recordat. Med. 2 | CareClinic | Biva | DayMedy | Medical Reminder | **Tempomedic** |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Plataforma** | Android | iOS | iOS/Android | Android | iOS/Android | Android/iOS | **Android/Ordenador** |
| **Recordatorios de medicación** | 🟩 | 🟩 | 🟩 | 🟩 | 🟩 | 🟩 | **🟩** |
| **Recordatorios de citas médicas** | 🟩 | 🟩 | 🟩 | 🟩 | 🟩 | 🟩 | **🟩** |
| **Configuración de pauta (X horas / días)** | 🟩 | 🟩 | 🟩 | 🟩 | 🟨 | 🟩 | **🟩** |
| **Distinción notificación / alarma sonora** | 🟥 | 🟨 | 🟥 | 🟥 | 🟥 | 🟥 | **🟩** |
| **Registro de tomas (tomada/pospuesta/omitida)** | 🟨 | 🟩 | 🟩 | 🟩 | 🟨 | 🟨 | **🟩** |
| **Control de inventario de pastillas** | 🟩 | 🟩 | 🟥 | 🟨 | 🟥 | 🟥 | **🟥 (¿Futuro?)** |
| **Multiperfil (hijos, mayores)** | 🟥 | 🟥 | 🟩 | 🟩 | 🟩 | 🟥 | **🟥 (¿Futuro?)** |
| **Sincronización con calendario nativo** | 🟥 | 🟥 | 🟥 | 🟥 | 🟨 | 🟥 | **🟩** |
| **Funciona sin conexión (Offline)** | 🟨 | 🟨 | 🟥 | 🟥 | 🟥 | 🟩 | **🟩** |
| **Informes en PDF** | 🟥 | 🟩 (email) | 🟨 | 🟥 | 🟥 | 🟩 | **🟥** |
| **Telemedicina / consulta en línea** | 🟥 | 🟥 | 🟥 | 🟥 | 🟩 | 🟥 | **🟥** |
| **IA / asistente inteligente** | 🟥 | 🟥 | 🟥 | 🟥 | 🟥 | 🟥 | **🟥** |
| **Enfoque en accesibilidad (Texto grande)** | 🟥 | 🟥 | 🟥 | 🟥 | 🟥 | 🟩 | **🟩** |
| **Privacidad (Offline, sin nube, PIN)** | 🟨 | 🟨 | 🟥 | 🟥 | 🟥 | 🟩 | **🟩** |
| **Gratuita / sin registro obligatorio** | 🟨 | 🟨 | 🟨 | 🟨 | 🟨 | 🟩 | **🟩** |

(Leyenda: 🟩 Incluido | 🟨 Parcial o limitado | 🟥 No incluido)

##### 2.3.4.2. Justificación de la propuesta (Ventaja competitiva)

Tempomedic fundamenta su ventaja competitiva en dar respuesta directa a las carencias críticas detectadas tanto en las soluciones comerciales del mercado como en los resultados de nuestra encuesta realizada a 66 usuarios reales.
Mientras que las grandes plataformas (como CareClinic o DayMedy) imponen modelos de suscripción, registro obligatorio en la nube y pantallas saturadas de opciones complejas, Tempomedic prioriza la **simplicidad operativa, la accesibilidad universal y la privacidad absoluta de los datos de salud**.

Su propuesta de valor diferencial reside en tres pilares:

1. **Unificación en una sola vista ("Hoy"):** Integra en una única pantalla navegable las tomas de medicación y las citas médicas, cubriendo la necesidad expresada por el 59% de los encuestados.
2. **Sistema dual y preciso de avisos:** Es la única solución gratuita que permite al usuario diferenciar entre una notificación discreta (41% preferencia) y una alarma sonora continuada (20% preferencia) o ambas (39%), garantizando que las personas mayores o con deficiencias auditivas no omitan tomas.
3. **Privacidad y accesibilidad desde el diseño (*Privacy & Accessibility by Design*):** Funciona 100% offline sin necesidad de servidores externos ni registro obligatorio, protegiendo los datos con PIN local y ofreciendo una interfaz de alto contraste, tipografía escalable y botones táctiles adaptados al 70% de usuarios mayores de 46 años identificados en la investigación.

### 2.4. Partes interesadas

#### 2.4.1 ¿En qué consiste?

El análisis de partes interesadas consiste en mapear a todas las personas, colectivos, departamentos o entidades que tienen interés en el proyecto o que se verán impactados directa o indirectamente por su implantación. En el contexto de Tempomedic, este mapeo es crítico debido a la naturaleza sensible de los datos tratados y a la brecha digital existente en el público objetivo.

#### 2.4.2 ¿Qué deben de hacer y aportar?

##### 2.4.2.1 Identificación exhaustiva

Se diferencian dos grandes bloques de actores:

- **Partes interesadas internas:**
  - **Equipo de desarrollo (Grupo 2):** encargados del diseño, prototipado y desarrollo de la aplicación. Formado por perfiles Frontend, Backend, QA Tester y Scrum Master.
  - **Tutor del módulo (Willman Acosta Lugo):** actúa como *Product Owner* académico, evaluando el cumplimiento de los criterios de evaluación del Real Decreto 405/2023 [4] y guiando el alcance del proyecto.
- **Partes interesadas externas:**
  - **Pacientes/Usuarios finales (Perfil principal):** personas con tratamientos crónicos o puntuales que necesitan gestionar su medicación y citas. Incluye un alto porcentaje de adultos mayores (según nuestra encuesta, el 70% supera los 46 años), lo que exige interfaces de alta accesibilidad.
  - **Cuidadores/Familiares (Perfil secundario):** personas que supervisan la medicación de dependientes.
  - **Profesionales sanitarios (Indirecto):** médicos y farmacéuticos que se benefician de una mayor adherencia al tratamiento por parte del paciente, aunque no interactúan directamente con la app en esta fase.
  - **Organismos reguladores (Indirecto):** la Agencia Española de Protección de Datos (AEPD), que vela por el cumplimiento del RGPD y la LOPDGDD [7].

##### 2.4.2.2 Análisis de poder e interés

Para gestionar eficazmente a los *stakeholders*, se aplica la matriz de poder vs. interés (Mendelow):

- **Alto poder / Alto interés (Gestionar de cerca):** el tutor del módulo y el equipo de desarrollo. Su implicación es total y las decisiones afectan al núcleo del proyecto.
- **Bajo poder / Alto interés (Mantener informados):** los pacientes y cuidadores. Aunque no deciden sobre el software, son los usuarios finales; su feedback a través de la encuesta ha definido el diseño de la interfaz (UI/UX).
- **Alto poder / Bajo interés (Mantener satisfechos):** organismos reguladores (AEPD). No intervienen en el día a día, pero sus normas condicionan la arquitectura (privacidad desde el diseño).
- **Bajo poder / Bajo interés (Monitorizar):** profesionales sanitarios, cuyo interés aumentará en futuras fases si se integran APIs de historiales clínicos.

##### 2.4.2.3 Aportación documental

##### 2.4.2.3.1 Matriz de Interesados (Poder vs. Interés)

| Rol / Grupo | Tipo (Interno/Externo) | Expectativas principales | Nivel de influencia | Estrategia de comunicación recomendada |
| :--- | :--- | :--- | :--- | :--- |
| **Equipo de desarrollo** | Interno | Claridad en los requisitos, cumplimiento de plazos, buena comunicación. | Alto | Reuniones diarias (Daily Scrum), tablero de GitHub Projects. |
| **Tutor del Proyecto** | Interno | Rigor técnico, cumplimiento normativo y de los RA del currículo. | Alto | Tutorías programadas, entregas documentales vía repositorio. |
| **Paciente / Mayor** | Externo | Facilidad de uso, recordatorios fiables, texto legible, no fallos. | Bajo | Encuestas (fase de diseño), pruebas de usabilidad (fase de test). |
| **Cuidador / Familiar** | Externo | Delegación de alertas, control de tomas omitidas. | Bajo | (Futuro) Manual de usuario y guías de accesibilidad. |
| **AEPD / Reguladores** | Externo | Cumplimiento estricto del RGPD, seguridad de datos sensibles. | Alto | Documentación técnica (Privacy by Design), políticas de privacidad. |
| **Profesionales Sanitarios** | Externo | Mejora de la adherencia al tratamiento. | Bajo | Informes/documentación generada por el paciente (fase 2). |

### 2.5. Estudio de viabilidad técnica

#### 2.5.1 ¿En qué consiste?

Demuestra de forma razonada que el equipo y la infraestructura disponible cuentan con la capacidad técnica necesaria para construir, integrar y desplegar la solución con garantías. Dado que Tempomedic se encuentra en su fase de prototipado, esta viabilidad se centra en la elección del *stack*(conjunto de herramientas, lenguajes de programación, bases de datos y frameworks) para el prototipo de escritorio y la preparación para el salto a móvil.

#### 2.5.2 ¿Qué deben hacer y aportar?

##### 2.5.2.1 Pila tecnológica (Tech Stack)

La elección del *stack* se ha realizado priorizando la robustez, el conocimiento previo del equipo (curva de aprendizaje) y la capacidad de generar interfaces accesibles.

- **Lenguaje:** **Java (JDK 17 o superior)**. Lenguaje maduro, tipado y multiplataforma, núcleo del ciclo DAM.
- **Interfaz Gráfica:** **Java Swing con NetBeans Matisse**. Se utiliza el editor visual para agilizar la maquetación de las 5 vistas principales. Para solventar la estética anticuada de Swing, se integra la librería **FlatLaf (v3.7.2)** [8]. Esta librería es crucial porque permite implementar temas claros/oscuros y mejorar el contraste visual, es un requisito indispensable para la accesibilidad de usuarios mayores.
- **Arquitectura:** **MVC (Modelo-Vista-Controlador)**. Permite separar la lógica de negocio (Modelo) de la interfaz (Vista) y de la gestión de eventos (Controlador).
- **Gestión de dependencias:** **Apache Maven**. Facilita la inclusión de librerías externas (como FlatLaf) y el empaquetado del proyecto.
- **Persistencia:** en el Sprint 1, los datos se gestionan **en memoria**. Para fases posteriores, se prevé el uso de SQLite (local) o PostgreSQL (servidor).

##### 2.5.2.2 Requisitos de hardware y despliegue

- **Equipos de desarrollo:** ordenadores personales con Windows/Linux, 8GB de RAM mínimo (recomendado 16GB) y JDK instalado.
- **Equipos cliente (Prototipo actual):** cualquier equipo de escritorio con JRE instalado. Al ser Swing, el consumo de recursos es bajo, lo que garantiza su funcionamiento en equipos antiguos de centros de salud o de usuarios finales.
- **Equipos cliente (Producto final):** dispositivos móviles con Android 8.0 o superior ( 26+), garantizando cobertura para más del 90% de los dispositivos del mercado.

##### 2.5.2.3 Curva de aprendizaje y madurez técnica

El equipo posee conocimientos sólidos en Java y Swing. Sin embargo, la introducción de **FlatLaf** supone un reto inicial. Para mitigar el riesgo (identificado en el apartado 8), se ha realizado un *Tech Spike* temprano [9] para validar su integración.

- **Resultado del Spike:** se ha comprobado que la inicialización de FlatLaf mediante `FlatLightLaf.setup()` y el cambio dinámico a modo oscuro mediante `FlatDarkLaf.setup()` funcionan correctamente en el prototipo de NetBeans sin romper la navegación por teclado.
- **Accesibilidad:** el equipo ha tenido que formarse en los principios de las pautas WCAG 2.1 y la norma UNE-EN 301 549 [10] para garantizar que los componentes (botones, textos, contrastes) cumplan con los requisitos legales de accesibilidad.

##### 2.5.2.4 Aportación documental

###### 2.5.2.4.1 Ficha técnica del stack de desarrollo y entorno de ejecución

| Componente | Tecnología / Herramienta | Justificación técnica |
| :--- | :--- | :--- |
| **Lenguaje** | Java (JDK 17) | Conocimiento del equipo, robustez, multiplataforma. |
| **GUI** | Swing + NetBeans Matisse | Desarrollo rápido de UI, editor visual integrado. |
| **Look & Feel** | FlatLaf 3.7.2 | Mejora de usabilidad, contraste y soporte de temas oscuros (WCAG). |
| **Arquitectura** | Patrón MVC | Separación de responsabilidades, mantenibilidad y testabilidad. |
| **Dependencias** | Apache Maven | Gestión automatizada de librerías y ciclo de vida. |
| **Persistencia (Sprint 1)** | Estructuras en memoria (Colecciones Java) | Suficiente para validar la lógica del prototipo sin sobrecargar el diseño. |
| **Persistencia (Futuro)** | SQLite / Room | Almacenamiento local offline (requisito de privacidad de la app). |
| **Control de versiones** | Git / GitHub | Trazabilidad de cambios y gestión ágil del Sprint. |

###### 2.5.2.4.2 Conclusión explícita sobre la viabilidad técnica del desarrollo

El desarrollo de Tempomedic es **técnicamente viable**. El uso de Java, Swing y Maven se alinea perfectamente con las competencias adquiridas en el ciclo formativo de DAM. La integración de FlatLaf soluciona la principal debilidad visual de Swing y garantiza que el prototipo pueda cumplir con los requisitos de accesibilidad exigidos. La separación mediante MVC asegura que, de cara a futuros sprints, la migración de la lógica desde el prototipo de escritorio hacia una aplicación móvil (Android o multiplataforma) sea escalable, reutilizando gran parte del modelo de datos y las reglas de negocio.

### 2.6. Estudio de viabilidad económica

**¿En qué consiste?**

Antes conviene decidir que debe demostrar el siguiente desembolso: problema existente, solución, integración viable, que un cliente pagará o que el servicio pueda crecer sin desbordar la operación. Cuando estás preguntas ya están resuelta, se pasa a una propuesta verificable. 

En primer lugar se utilizaría la autofinanciación. Permite decidir con rdez y conservar el control ya que es adecuada para entrevistas, definición de producto, prototipo o prueba técnica acotada. El error que tiene es que aparece cuando se usa el ahorro personal para construir durante meses sin una condición clara de continuidad. 

Una ayuda puede financiar innovación sin diluir la participación de los fundadores, pero no tidas las aplicaciones son proyectos subvencionables. 

Esta fase contempla el coste del personal técnico de los 4 integrantes durante el periodo de desarrollo de la aplicación. Contamos desde mediados de septiembre hasta mediados de febrero:

| Concepto | Detalle / Horas | Coste Unitario (€/h) | Coste Total (€) |
| :--- | :--- | :--- | :--- |
| **Personal Técnico** | 4 personas × 192 h/persona = 768 horas totales | 15,00 €/h | 11.520,00 € |
| **Equipos e Infraestructura de Hardware** | Amortización de 4 portátiles/PCs durante los 6 meses de proyecto | 100,00 €/equipo | 400,00 € |
| **Licencias y Herramientas Software** | NetBeans, Java JDK, GitHub (Plan Free), Figma | 0,00 € (Free) | 0,00 € |
| **Diseño UI/UX y Encuesta de Mercado** | Creación de prototipos y análisis de datos (75 encuestados) | Incluido en horas de personal | 0,00 € |
| **Total Costes de Desarrollo** | | | **11.920,00 €** |

Dado que Tempomedic adopta una arquitectura Offline-First con almacenamiento 100% local en el dispositivo del usuario, la aplicación no requiere servidores backend dedicados ni bases de datos en la nube para funcionar en esta primera versión. Esto reduce los costes fijos de mantenimiento a una cifra prácticamente nula:

| Concepto | Periodicidad | Coste Anual (€) |
| :--- | :--- | :--- |
| **Servidores Backend / Base de Datos** | N/A (Persistencia local en el dispositivo) | 0,00 € |
| **Dominio y Hosting Web Informativo** | Anual (Página web básica de soporte/privacidad) | 36,00 € |
| **Mantenimiento y Corrección de Bugs** | 20 horas/año de soporte técnico - 45€/h | 900,00 € |
| **Total Costes Mantenimiento Anual** | | **936,00 €/año** |

1. Baja barrera financiera. Gracias al aprovechamiento de tecnologías Open Source (Java Swing, NetBeans Matisse) y a la ausencia de infraestructura Cloud debido a la arquitectura Privacy by Design (almacenamiento local), los costes fijos de operación son extremadamente bajos (menos de 36 €/mes).
2. Sostenibilidad del Proyecto. Al desarrollarse como proyecto intermodular de 2º de DAM entre septiembre y febrero, el coste de desarrollo no supone un desembolso líquido real, sino la valoración económica de la dedicación del equipo. De cara a una futura producción, la baja estructura de costes permite mantener la aplicación de forma completamente sostenible.

La partida principal del presupuesto corresponde al coste del equipo técnico, integrado por los 4 desarrolladores del proyecto. El cálculo se proyecta a lo largo del periodo lectivo completo del proyecto (de septiembre a febrero, equivalente a 24 semanas lectivas), estimando un promedio de 8 horas semanales por integrante dedicadas al diseño, programación, pruebas y documentación:

**Estimación de costes de desarrollo**

* **Tarifa de coste horario de referencia:** 15,00 €/hora (perfil desarrollador júnior DAM).
* **Horas totales por desarrollador:** 24h\ 8h\Semana = 192 horas.
* **Cómputo global del equipo:** 192h \4 integrantes = 768 horas.
  
| Perfil / Rol | Integrante(s) | Horas Totales | Coste Hora (€) | Coste Total (€) |
| :--- | :--- | :---: | :---: | :---: |
| **Scrum Master & Backend Dev** | Santiago González y Jorge Espejo | 192 h | 15,00 € | 2.880,00 € |
| **Diseño UI/UX & Frontend Dev** | Santiago González y Alba Durán | 192 h | 15,00 € | 2.880,00 € |
| **Frontend & QA Tester** | Alba Durán, María Dolores Barba | 192 h | 15,00 € | 2.880,00 € |
| **Persistencia & Documentación** | Los 4 | 192 h | 15,00 € | 2.880,00 € |
| **Subtotal Costes de Desarrollo** | **4 integrantes** | **768 h** | — | **11.520,00 €** |

**Estimación de costes de infraestructura y licencias**

Para el desarrollo del proyecto durante los 6 meses de duración (septiembre a febrero), el equipo emplea sus propios equipos informáticos. Se aplica la fórmula lineal de amortización contable recomendada para equipamiento informático (vida útil de 4 años / 48 meses):

Amortización mensual por equipo = Valor medio del equipo (800 €)/48 meses = 16,67€/mes.

* **Cómputo por equipo:** 16,67€/mes durante 6 meses = 100,02€ por equipo.

| Equipamiento | Cantidad | Valor Estimado | Periodo de Uso | Amortización Total |
| :--- | :---: | :---: | :---: | :---: |
| Ordenadores portátiles / de sobremesa | 4 | 800,00 € / unidad | 6 meses | **400,08 €** |

##### Suscripciones a Servicios Cloud
Siguiendo los principios de Privacy by Design e inclusión local, la versión actual de Tempomedic almacena los datos de salud de forma 100% local en el dispositivo del usuario. 

* **Servidores backend (BBDD /  Cloud):** **0,00 €** (No requiere infraestructura de pago en la nube en esta fase).
* **Hosting y Dominio Web Informativo (Soporte RGPD):** Registro de dominio `.es` y servidor estático básico para publicar la política de privacidad obligatoria y dar soporte técnico **36,00 €/año**.

##### Certificados Digitales y Firma de Código
Para garantizar la autenticidad e integridad del ejecutable distribuido y evitar alertas del sistema operativo durante la instalación:

* **Cuenta de Desarrollador Google Play Store:** tasa única exigida por Google para la firma, verificación de identidad del desarrollador y despliegue del paquete `.apk` oficial **23,00 €**.

**Herramientas de Desarrollo y Entornos de Trabajo**
Se estima el gasto energético derivado del uso continuo de los 4 equipos de cómputo durante las 24 semanas lectivas del proyecto (septiembre a febrero):

* **Potencia media por equipo:** 200W por hora (ordenador portátil en trabajo de desarrollo).
  
* **Consumo total de horas:** 768 horas totales de desarrollo.
  
* **Consumo energético acumulado:** 768h \0,36€ = 276,48€.
  
* **Precio medio de la energía:** 0,36€ hora.

##### Conectividad y Red
Durante la etapa de desarrollo y pruebas, el equipo requiere conexión a Internet para el control de versiones en GitHub, la descarga de librerías en NetBeans y la comunicación:

* **Infraestructura de red:** conexión de fibra óptica residencial/académica existente (coste prorrateado atribuible al proyecto) **10,00 €/mes**.
  
* **Cómputo total (6 meses):** 10,00€/mes \6 meses = 60,00€.

##### Previsión de Soporte Técnico Post-Despliegue
Tras la entrega del software en febrero y su implantación inicial, se establece un plan de mantenimiento y soporte técnico para garantizar la estabilidad operativa de la aplicación:

* **Mantenimiento correctivo y parches (1.er año):** estimación de 20 horas/año dedicadas a la resolución de incidencias, actualización a nuevas versiones de Android/Java y corrección de pequeños errores reportados por usuarios.
  
* **Tarifa de soporte:** 72,00€ por cada 100 líneas de código.
  
* **Presupuesto anual de soporte:** 72€ la hora x 20 horas = 1440€.


**Presupuesto desglosado**

Se presenta la tabla detallada y consolidada de partidas presupuestarias para el desarrollo, implantación y mantenimiento inicial de Tempomedic. Se agrupan los costes de Personal, Hardware, Software/Servicios, Suministros y una reserva obligatoria de Contingencias:

| Categoría / Partida | Descripción / Criterio de Cálculo | Importe (€) | % s/ Subtotal |
| :--- | :--- | :---: | :---: |
| **1. PERSONAL (Recursos Humanos)** | **768 horas totales** (4 desarrolladores × 192 h a 15,00 €/h durante 6 meses) | **11.520,00 €** | **94,94 %** |
| • Santiago González, Jorge Espejo | Scrum Master & Backend Dev (192 h) | 2.880,00 € | — |
| • Alba Durán, Santiago González | UI/UX & Frontend Dev (192 h) | 2.880,00 € | — |
| • Alba Durán, María Dolores Barba | Frontend & QA Tester (192 h) | 2.880,00 € | — |
| • Los 4 miembros del equipo | Persistencia & Documentación (192 h) | 2.880,00 € | — |
| **2. HARDWARE** | **Amortización contable a 6 meses** | **400,08 €** | **3,30 %** |
| • Equipos de cómputo | Amortización de 4 ordenadores (800 €/unidad, vida útil 4 años) | 400,08 € | — |
| **3. SOFTWARE Y SERVICIOS** | **Licencias, despliegue e infraestructura** | **53,00 €** | **0,44 %** |
| • Herramientas y SDK | NetBeans IDE, GitHub Free, Figma (Free) | 0,00 € | — |
| • Cuenta de Desarrollador | Registro en Google Play Console (Pago único) | 23,00 € | — |
| • Hosting y Dominio Web | Dominio `.es` y alojamiento para soporte técnico y política RGPD| 30,00 € | — |
| **4. SUMINISTROS Y RED** | **Consumos indirectos de la fase de desarrollo** | **113,04 €** | **0,93 %** |
| • Electricidad | Consumo de 200 kWh (4 equipos × 768 h a 0,36 €/kWh) | 276,48€ | — |
| • Conectividad | Conexión a red / fibra óptica durante los 6 meses de proyecto | 60,00 € | — |
| **SUBTOTAL PRESUPUESTO BASE** | **Suma de partidas directas e indirectas** | **12.086,12 €** | **100,00 %** |
| **5. CONTINGENCIAS (5%)** | **Reserva para riesgos no previstos e imprevistos técnicos** | **604,31 €** | **5,00 %** |
| **PRESUPUESTO TOTAL PROYECTO** | **Inversión Inicial Total de Desarrollo (Sep - Feb)** | **24.777,27 €** | — |

**Análisis breve del retorno de la inversión (ROI)**

* **Escenario inicial:** las ausencias sin cancelar a citas de atención primaria o especializada representan una pérdida de tiempo médico y una sobrecarga administrativa de reprogramación manual.
* **Impacto con Tempomedic:** la centralización del módulo de citas y sus recordatorios locales disminuyen las faltas de asistencia no planificadas en una tasa estimada del **25%**.
* **Estimación de ahorro:** considerando un coste medio de 40,00€ por consulta médica perdida en el sistema de salud, por cada 100 usuarios activos que eviten una falta anual, se genera un ahorro directo para la entidad usuaria.

##### Reducción de recaídas y complicaciones por falta de adherencia al tratamiento

* **Escenario inicial:** según la OMS y Quirónsalud citados en la investigación, entre el 20% y el 60% de los errores y faltas de adicciones en medicación originan daños a la salud que requieren atención de urgencias o visitas médicas extraordinarias.
  
* **Impacto con Tempomedic:** la automatización de avisos locales en el 73% de usuarios que sufren olvidos reduce las complicaciones derivadas del incumplimiento terapéutico.
  
* **Estimación de ahorro:** evitar 5 visitas a urgencias al año en un colectivo de pacientes polimedicados (coste promedio de urgencia médica: 180,00 €) supone un ahorro operativo para la entidad sanitaria de:

Ahorro asistencial por urgencias = 5 urgencias evitadas al año / 180,00€ = 900,00€

##### Ahorro de tiempo en la labor del cuidador o personal de supervisión

* **Escenario inicial:** los cuidadores o personal de apoyo dedican de media 15 minutos diarios a la revisión manual de pastilleros y confirmación telefónica de tomas.
  
* **Impacto con Tempomedic:** el seguimiento mediante el panel "Hoy" e histórico de adherencia ahorra hasta un 60% del tiempo de verificación manual.
  
* **Estimación de ahorro de gestión:** reducción de 9 minutos diarios por paciente.

A una tarifa de personal asistencial de 12,00 €/h, representa un ahorro de 657,00 €/año por paciente supervisado.

### 2.7. Estudio de viabilidad legal y normativa

#### 2.7.1. Protección de datos personales

El desarrollo y despliegue de Tempomedic cumple estrictamente con el marco legal europeo y español regulado por el Reglamento General de Protección de Datos (RGPD, Reglamento UE 2016/679) y la Ley Orgánica 3/2018, de 5 de diciembre, de Protección de Datos Personales y garantía de los derechos digitales (LOPDGDD).

#### Identificación de los datos recabados

La aplicación procesa dos categorías diferenciadas de datos de carácter personal:

1. **Datos identificativos y de acceso:** Correo electrónico, nombre o apodo, hash de la contraseña de la cuenta y PIN local opcional de 4 dígitos.
2. **Datos de salud (Categoría especial, Art. 9 RGPD):** Nombres de medicamentos, dosis, pautas de toma (frecuencias y horarios), historial de seguimiento diario de tomas (marcadas como tomada, pospuesta u omitida) y la agenda de citas médicas (especialidades, médicos y lugares).

#### Base de legitimación jurídica

- **Ejecución contractual / relación de servicio (Art. 6.1.b RGPD):** Aplica a la gestión de las credenciales de la cuenta de usuario.
- **Consentimiento explícito e inequívoco (Art. 6.1.a y Art. 9.2.a RGPD):** Exigido obligatoriamente para el tratamiento de datos de salud mediante una casilla de verificación (*checkbox*) desmarcada por defecto en el formulario de registro, vinculada a la Política de Privacidad de Tempomedic.

#### Medidas de diseño orientadas a la privacidad (Privacy by Design y Privacy by Default)

Atendiendo al principio de Privacidad desde el Diseño y por Defecto (Art. 25 RGPD):

- **Control de Acceso basado en Roles (RBAC):** Garantiza que los módulos de datos y repositorios restringen el acceso exclusivamente al usuario propietario.
- **Cifrado y hashing seguro de credenciales:** Las contraseñas se almacenan procesadas mediante algoritmos de hashing lento con sal aleatoria (*salting*) BCrypt / Argon2id. La aplicación no almacena contraseñas en texto claro.
- **Persistencia local restrictiva (Privacy by Default):** Todos los registros de tratamientos y citas permanecen exclusivamente en el almacenamiento local del dispositivo móvil durante la fase actual del software.
- **Capa adicional de protección física:** Opción de bloqueo al iniciar la app mediante PIN de 4 dígitos o biometría simulada.

#### Derechos ARSOPL y política de retención

Tempomedic asegura el ejercicio completo de los derechos de Acceso, Rectificación, Supresión, Oposición, Portabilidad y Limitación del tratamiento. A través de la pantalla de Ajustes, la función `Eliminar cuenta` realiza la supresión física, inmediata e irreversible de todas las credenciales y registros locales del usuario en el dispositivo

#### 2.7.2. Propiedad intelectual y licencias

El proyecto Tempomedic respeta la normativa europea y nacional sobre propiedad intelectual (Real Decreto Legislativo 1/1996, de Ley de Propiedad Intelectual), asegurando el uso legítimo del software y de todos los componentes de terceros integrados en la pila tecnológica.

#### Licencia elegida para el proyecto

Tempomedic se distribuye bajo la **Licencia MIT**. Se ha seleccionado esta licencia de código abierto de carácter permisivo por los siguientes motivos:

- **Ámbito académico y colaborativo:** Facilita la reutilización del código y la auditoría por parte del equipo docente y la comunidad de desarrolladores.
- **Flexibilidad y protección:** Otorga libertad para usar, copiar, modificar y redistribuir el software, exigiendo únicamente la conservación del aviso de copyright original, al tiempo que exime a los autores de cualquier responsabilidad o garantía.

#### Inventario de licencias de dependencias

A continuación se detalla el inventario de las librerías y componentes de terceros integrados mediante el gestor de dependencias Maven (`pom.xml`) y el entorno de ejecución Java:

| Componente / Librería | Versión | Uso / Módulo en la App | Licencia de Terceros | Compatibilidad con MIT |
| :--- | :--- | :--- | :--- | :--- |
| **FlatLaf** | 3.x | Look and Feel moderno de Swing, temas claro/oscuro y componentes visuales adaptados | Apache License 2.0 | **Totalmente compatible** (Permisiva, requiere conservar avisos de licencia). |
| **JUnit Jupiter** | 5.x | Framework de pruebas unitarias y automatizadas en entorno de desarrollo (`test`) | Eclipse Public License 2.0 (EPL 2.0) | **Compatible** (Uso aislado en fase de compilación/test sin afectación de código final). |
| **Java Swing (OpenJDK)** | JDK 21 | Framework de interfaz gráfica de usuario y gestión de eventos de ventana | GPLv2 + Classpath Exception | **Totalmente compatible** (La cláusula *Classpath Exception* permite enlazado dinámico sin forzar GPL). |
| **NetBeans Layout Library** | Bundled | Generación de layouts dinámicos (`GroupLayout`) mediante el diseñador visual Matisse | BSD 3-Clause / Apache 2.0 | **Totalmente compatible** (Licencia permisiva sin restricciones de redistribución). |

#### Análisis de compatibilidad jurídica

El análisis del árbol de dependencias confirma la **ausencia total de Incompatibilidades legales**:

1. **Compatibilidad Apache 2.0 y MIT:** La librería gráfica **FlatLaf** opera bajo Apache 2.0, la cual permite la integración directa con proyectos bajo licencia MIT siempre que se mantenga el fichero de licencias de la librería.
2. **Exención de Copyleft de la JVM:** Aunque OpenJDK se distribuye bajo GPLv2, la presencia explícita de la excepción *Classpath Exception* garantiza que las aplicaciones desarrolladas sobre Java Swing no queden sujetas a la obligación de redistribuirse bajo GPL pura.

#### 2.7.3. Accesibilidad y otros requisitos aplicables

La accesibilidad universal se ha integrado como un requisito no funcional desde el inicio del diseño de Tempomedic, atendiendo a la normativa legal europea y nacional así como a las limitaciones sensoriales y motrices identificadas en la encuesta previa de necesidades.

#### Adopción de principios de accesibilidad y marco normativo

El desarrollo de las interfaces gráficas sigue los cuatro principios rectores de las Pautas de Accesibilidad para el Contenido Web (WCAG 2.2 Nivel AA) y la norma UNE-EN 301 549:2022 sobre requisitos de accesibilidad para productos y servicios TIC:

1. **Perceptible:** La información visual respeta ratios de contraste exigentes y no depende únicamente del color.
2. **Operable:** La totalidad de las acciones se pueden ejecutar por teclado de forma secuencial y estructurada.
3. **Comprensible:** Los textos, botones y estados son claros, legibles y previsibles.
4. **Robusto:** Los componentes Swing incorporan información semántica para lectores de pantalla de asistencia.

#### Justificación de decisiones en la interfaz de usuario

| Criterio de Accesibilidad | Especificación Técnica en Tempomedic | Justificación Normativa y Emprírica |
| :--- | :--- | :--- |
| **Contraste cromático** | Colores corporativos: `#3B6A76` (Azul oscuro), `#BAD1D9` (Azul claro), `#FFFFFF` (Blanco), `#000000` (Negro) y `#9BE5AA` (Verde). El texto principal (`#000000` o `#3B6A76`) sobre fondos claros (`#FFFFFF` o `#BAD1D9`) alcanza ratios de contraste superiores a **4.5:1**. | Supera el umbral exigido por WCAG 2.2 (Criterio 1.4.3 Nivel AA) para lectura cómoda sin fatiga visual. |
| **Doble codificación de estados** | Toda indicación de toma o cita combina icono gráfico y etiqueta de texto explícita (*"Tomada"*, *"Pospuesta"*, *"Omitida"*). | Responde al dato empírico donde el 29 % de los encuestados no distingue iconos médicos aislados y a WCAG 2.2 (Criterio 1.4.1). |
| **Escalabilidad de fuentes** | Tipografía Sans-Serif con tres modos de escala global seleccionables en Ajustes:<br>- **Normal:** Botones 14pt \| Texto 18pt \| Encabezados 24pt<br>- **Grande:** Botones 18pt \| Texto 22pt \| Encabezados 30pt<br>- **Muy grande:** Botones 22pt \| Texto 26pt \| Encabezados 36pt | Garantiza la legibilidad al ~70 % de usuarios encuestados con 46 años o más, dando cumplimiento al Criterio 1.4.4 de WCAG 2.2. |
| **Navegación por teclado** | Recorrido de foco con tabulación lógica (`Tab` / `Shift+Tab`), activación por `Enter` / `Espacio` y cancelación por `Esc`. Indicador de foco visible (*focus ring*). | Cumple con la operabilidad sin ratón establecida en la norma UNE-EN 301 549 (Sección 11.3) y WCAG 2.2 (Criterios 2.1.1 y 2.4.7). |
| **Lectores de pantalla y resolución** | Declaración de `AccessibleContext` (`AccessibleName`, `AccessibleDescription`) en componentes Swing. Resolución de pantalla adaptada a ordenador a **1920 x 1080 px** (mínimo soportado **1280 x 720 px**). | Facilita la interpretación por tecnologías de asistencia como NVDA o JAWS (UNE-EN 301 549, Sección 11.5) y asegura un maquetado claro en escritorio. |

### 2.8. Análisis de riesgos inicial
### 2.8.1. Identificación de riesgos

Durante la fase inicial de planificación de **Tempomedic**, se han identificado varios riesgos potenciales que podrían afectar al desarrollo del software o al cumplimiento del calendario de entregas. Anticiparnos a estos problemas nos permite establecer medidas preventivas desde el primer momento:

#### 1. Curva de aprendizaje en la librería de diseño (*FlatLaf*)
* **Descripción:** Al ser la primera vez que trabajamos con la librería *FlatLaf* para personalizar la interfaz en Java Swing, es posible que dedicamos más tiempo del previsto a maquetar las pantallas o solucionar pequeños desajustes visuales.
* **Impacto:** Medio (podría retrasar ligeramente la entrega de los prototipos de la interfaz).
* **Solución:** Priorizar el uso de componentes estándar de la librería, no recargar las pantallas con diseños innecesariamente complejos y realizar pruebas de interfaz desde las primeras iteraciones.

#### 2. Rendimiento en equipos de prestaciones reducidas
* **Descripción:** Dado que la aplicación requiere gestionar eventos e hilos en segundo plano para el sistema de avisos y notificaciones offline, el programa podría consumir más recursos de los deseados en ordenadores antiguos.
* **Impacto:** Medio.
* **Solución:** Optimizar el código evitando procesos en bucle innecesarios, liberar correctamente los recursos de memoria y probar el programa en equipos menos potentes para garantizar su fluidez.

#### 3. Incidencias en la compilación y empaquetado multiplataforma (`.jar`)
* **Descripción:** Al empaquetar el proyecto para generar el ejecutable final, suelen surgir fallos con las rutas relativas de las imágenes, los archivos de persistencia local o las dependencias de las librerías al probarlo fuera del entorno de desarrollo (NetBeans).
* **Impacto:** Alto (dificultaría la ejecución del programa en otros ordenadores).
* **Solución:** Utilizar siempre métodos estándar de Java para la carga de recursos (`getResource`), gestionar las dependencias de forma limpia y verificar el funcionamiento del archivo ejecutable en diferentes sistemas operativos antes de las entregas.

#### 4. Desviación del alcance inicial del proyecto (*Scope Creep*)
* **Descripción:** Durante el desarrollo pueden surgir ideas de nuevas funcionalidades (como la sincronización en la nube o bases de datos externas) que nos tienten a abarcarlas, poniendo en riesgo el tiempo necesario para completar las partes obligatorias del Sprint.
* **Impacto:** Alto (riesgo de no cumplir los plazos acordados en la planificación).
* **Solución:** Mantener el foco en el Producto Mínimo Viable (MVP) con persistencia local y registrar las nuevas propuestas en el *Backlog* como posibles mejoras para versiones futuras.

### 2.8.2. Evaluación de riesgos

Una vez identificados los riesgos iniciales del proyecto, se procede a su evaluación cualitativa analizando dos variables principales: **Probabilidad de ocurrencia** (Baja, Media, Alta) e **Impacto en el proyecto** (Bajo, Medio, Alto). Esta valoración permite determinar el nivel de riesgo global y priorizar los planes de mitigación correspondientes.

| ID | Riesgo Identificado | Probabilidad | Impacto | Nivel de Riesgo Global | Prioridad de Atención |
| :---: | :--- | :---: | :---: | :---: | :---: |
| **R01** | Curva de aprendizaje y adaptación a la librería gráfica *FlatLaf* | Media | Medio | **Medio** | Media |
| **R02** | Rendimiento y consumo de recursos en equipos cliente antiguos | Baja | Medio | **Bajo** | Baja |
| **R03** | Incidencias en la compilación y empaquetado multiplataforma .jar| Media | Alto | **Alto** | Alta |
| **R04** | Desviación del alcance inicial del proyecto | Alta | Alto | **Crítico** | Muy Alta |

### 2.8.3. Plan de mitigación y contingencia de riesgos

Para dar respuesta a los riesgos evaluados en el proyecto **Tempomedic**, se establece un plan dual por cada incidencia detectada: una **acción preventiva** (orientada a reducir la probabilidad de que el problema ocurra) y un **plan de contingencia** (medida de reacción rápida si el riesgo llega a materializarse).

#### 1. Riesgo R01: Curva de aprendizaje y adaptación a la librería gráfica *FlatLaf*
* **Acción preventiva:** Acotar el diseño visual de la interfaz a componentes estándar soportados por *FlatLaf*, evitando personalizaciones excesivamente complejas y realizando pruebas de maquetación tempranas en las primeras iteraciones.
* **Plan de contingencia:** Si la integración de la librería se demora o genera fallos críticos de estilo, se prescindirá de los elementos visuales avanzados y se recurrirá al diseño visual clásico por defecto de Java Swing para garantizar la entrega a tiempo de las vistas.

#### 2. Riesgo R02: Rendimiento y consumo de recursos en equipos cliente antiguos
* **Acción preventiva:** Optimizar el código fuente evitando bucles o escuchas innecesarias (*isteners) y gestionando de forma eficiente los hilos en segundo plano destinados a los recordatorios y alarmas.
* **Plan de contingencia:** Si se detectan ralentizaciones en equipos de gama baja, se programarán revisiones específicas de rendimiento y se limitarán las actualizaciones gráficas automáticas de la pantalla principal.

#### 3. Riesgo R03: Incidencias en la compilación y empaquetado multiplataforma (`.jar`)
* **Acción preventiva:** Estandarizar estrictamente el uso de rutas relativas mediante los métodos nativos de Java para la carga de recursos, imágenes y ficheros de persistencia local.
* **Plan de contingencia:** Si el archivo ejecutable final (`.jar`) presenta fallos de rutas o dependencias al probarlo fuera de NetBeans, se reestructurará el empaquetado utilizando herramientas de compilación estables (como Maven) y se generará una guía interna de ejecución para asegurar su portabilidad.

#### 4. Riesgo R04: Desviación del alcance inicial del proyecto 
* **Acción preventiva:** Fijar de manera estricta los requisitos funcionales obligatorios del MVP y congelar los cambios estructurales mayores durante el desarrollo del Sprint.
* **Plan de contingencia:** Si surgen nuevas ideas complejas o propuestas de ampliación (como bases de datos en la nube o sincronizaciones externas), estas serán automáticamente descartadas del desarrollo actual y trasladadas al *Backlog* como posibles mejoras para versiones futuras de la aplicación.

* ### 2.8.4.1. Matriz de Gestión de Riesgos

![matrizGestionDeRiesgos](img/matrizGestionDeRiesgos.png)


## 3. Planificación y Gestión del Proyecto — Sprint 3 (Tempomedic)

### 3.1. Metodología de desarrollo empleada

Para llevar a cabo el **Sprint 3** de **Tempomedic**, el equipo ha utilizado una combinación de dos metodologías: **Scrum** y **Waterfall (Cascada)**, un enfoque conocido como **Water-Scrum-Fall**. 

De esta forma, unimos lo mejor de cada una:
* **Scrum (para organizarnos como equipo):** Nos permite repartir las tareas de forma flexible, revisar cómo vamos avanzando cada pocos días y solucionar rápido cualquier problema que surja.
* **Waterfall o Cascada (para programar los componentes):** Nos obliga a seguir unos pasos ordenados al crear cada elemento de la interfaz (`Correo`, `Fecha`, `Hora`, `Password`, `Pin`, `BuscadorCentro` y `Medicamento`). Así, no pasamos al siguiente paso hasta que el anterior esté terminado y probado, evitando errores y tener que rehacer trabajo.

---

### 3.2. Operativa de trabajo (SCRUM)

Durante el **Sprint 3**, el equipo se organiza siguiendo las normas y roles básicos de Scrum adaptados a nuestro calendario de trabajo:

#### Roles del equipo
* **Product Owner:** Es quien define qué necesita la aplicación Tempomedic, decide qué tareas son más importantes y comprueba al final que cada componente funcione como se esperaba.
* **Scrum Master:** Se encarga de organizar el tablero de tareas, controlar que se respete la forma de trabajo, ayudar a resolver bloqueos y vigilar que el código y la documentación estén bien hechos.
* **Equipo de Desarrollo (Development Team):** Somos los encargados de diseñar, programar en Kotlin/Swing los componentes visuales, preparar sus archivos de configuración (`BeanInfo`) y comprobar que todo funcione correctamente.

#### Herramientas y seguimiento
* **Lista de tareas (Backlog):** Todas las tareas del sprint están anotadas y ordenadas en el tablero del proyecto, indicando qué hay que hacer, quién es el responsable de cada parte y en qué estado se encuentra (pendiente, en curso o terminada).
* **Resultado del Sprint (Incremento):** Al terminar el Sprint 3, entregamos todos los componentes visuales listos, probados y preparados para usarse en las pantallas principales de Tempomedic.

#### Reuniones del Sprint 3
| Reunión | Cuándo se hace | Para qué sirve en Tempomedic |
| :--- | :--- | :--- |
| **Sprint Planning** | Al empezar el Sprint | Repartimos los componentes entre los miembros del equipo, calculamos cuánto tiempo llevará cada uno y decidimos el orden en que hay que hacerlos. |
| **Daily Scrum** | Seguimiento periódico | Hacemos una puesta en común rápida para contar qué hemos hecho, qué vamos a hacer y si estamos atascados con algún fallo de código. |
| **Sprint Review** | Al terminar el trabajo técnico | Enseñamos los componentes funcionando (validación de textos, colores de error, botones de medicamentos, etc.) para comprobar que cumplen lo pedido. |
| **Sprint Retrospective** | Al cerrar el Sprint | Revisamos qué ha ido bien y qué podemos mejorar en la forma de organizarnos para el próximo sprint. |

---

### 3.3. Desarrollo técnico interno (Modelo Waterfall / Cascada)

Dentro del Sprint 3, cada componente visual se programa siguiendo un modelo en **Cascada (Waterfall)**, es decir, paso a paso y en un orden fijo que no se puede saltar:

1. **Paso 1 — Diseño del componente:**
   Antes de escribir código, decidimos cómo se va a ver el componente (colores, letra, bordes, texto de ayuda) y qué reglas debe cumplir (por ejemplo, que la fecha tenga formato `dd/mm/aaaa`, la hora `HH:mm` o la contraseña al menos 6 caracteres).
2. **Paso 2 — Programación de la base y sus propiedades:**
   Creamos la clase visual en Kotlin/Swing y definimos sus datos principales (como el texto del correo, la fecha, la hora o el estado del medicamento) junto con sus métodos para leerlos y cambiarlos.
3. **Paso 3 — Eventos y avisos (Listeners):**
   Una vez creada la parte visual, programamos los eventos que detectan lo que hace el usuario (escribir, pulsar un botón o salir de un campo) y avisan al resto de la aplicación de que algo ha cambiado, sin mezclar aquí la lógica interna del programa.
4. **Paso 4 — Configuración visual (`BeanInfo`):**
   Creamos los archivos descriptores (`*BeanInfo`) para que herramientas de diseño visual como NetBeans reconozcan nuestros componentes y muestren sus propiedades de forma clara.
5. **Paso 5 — Pruebas y documentación:**
   Probamos cada componente por separado para asegurarnos de que no falla, comprobamos que envía bien los avisos y dejamos todo explicado en la documentación del proyecto.

#### ¿Por qué usamos Waterfall?
Aplicar este orden paso a paso tiene tres ventajas claras para nuestro proyecto:
* **Un paso depende del anterior:** No se pueden programar los eventos de validación (Paso 3) si todavía no hemos creado las cajas de texto ni sus propiedades (Paso 2).
* **Código más limpio y ordenado:** Al separar el diseño visual de los eventos, evitamos mezclar el aspecto de la pantalla con el funcionamiento interno de la aplicación.
* **Evita errores de integración:** Al dejar cerrados y probados los nombres de las propiedades antes de crear los archivos `BeanInfo`, nos aseguramos de que los componentes encajen sin fallos en las pantallas finales de Tempomedic.

## Especificación y API pública de TarjetaToma

### 1. Propósito

Componente visual que representa una toma de medicación en la vista `Hoy` y permite marcarla como tomada, pospuesta u omitida.

No accede a repositorio ni base de datos: muestra datos, captura la interacción y notifica al exterior. El controlador persiste.

### 2. Anatomía

- Título: `<medicamento> <dosis> - <hora>` (ej. Paracetamol 650 mg - 14:00)
- Estado: texto con color representativo
- Tres botones: Tomada · Posponer · Omitida

### 3. Estados (enum EstadoToma)

| Estado | Texto | Color texto | Ratio sobre `#BAD1D9` |
| --- | --- | --- | --- |
| PENDIENTE | Pendiente | `#8F3E00` | 4,9:1 |
| TOMADA | Tomada | `#16642A` | 5,2:1 |
| POSPUESTA | Pospuesta | `#5B2C83` | 6,2:1 |
| OMITIDA | Omitida | `#A80004` | 5,0:1 |

Cálculo verificado con [WebAIM](https://webaim.org/resources/contrastchecker/).

### 4. Declaración de clase
`TarjetaToma extends JPanel implements Serializable`
Paquete: [COMPLETAR]

### 5. Constructores

| Firma | Nota |
| --- | --- |
| `public TarjetaToma()` | Obligatorio JavaBean. Estado inicial PENDIENTE |
| `public TarjetaToma(String medicamento, String hora, EstadoToma estado)` | Opcional, para uso desde código |

### 6. Propiedades

| Propiedad | Tipo | Por defecto | Getter / Setter | Bound |
| --- | --- | --- | --- | --- |
| medicamento | String | "Medicamento" | getMedicamento / setMedicamento | Sí |
| dosis | String | "" | getDosis / setDosis | Sí |
| hora | String ("HH:mm") | "00:00" | getHora / setHora | Sí |
| estado | EstadoToma | PENDIENTE | getEstado / setEstado | Sí |
| tamanoTexto | TamanoTexto (NORMAL, GRANDE, MUY_GRANDE) | NORMAL | getTamanoTexto / setTamanoTexto | Sí |
| textoEstado | String | derivado de estado | getTextoEstado (solo lectura) | No |

Decisión: `hora` es String porque el panel Properties de Matisse no ofrece editor para LocalTime. Validación de formato en el setter.

### 7. Eventos

- `addActionListener` / `removeActionListener`: se dispara al pulsar un botón.
- `addPropertyChangeListener` / `removePropertyChangeListener`
  (PropertyChangeSupport): notifica cambios de propiedades.

| Botón | Estado resultante | actionCommand |
| --- | --- | --- |
| Tomada | TOMADA | "TOMADA" |
| Posponer | POSPUESTA | "POSPONER" |
| Omitida | OMITIDA | "OMITIDA" |

Flujo al pulsar: la tarjeta ejecuta `setEstado(...)` -> se dispara el `PropertyChangeEvent` de "estado" -> se dispara el `ActionEvent`.

Tras pulsar, los botones siguen activos según cuál pulses: 
Si pulsas `Tomada` los botones desaparecen, en los otros casos no.

### 8. Accesibilidad

- Objetivo WCAG 2.2 AA y UNE-EN 301 549.
- Estado siempre con texto. Contraste ≥ 4,5:1 en texto; borde de botones ≥ 3:1.
- Navegación por teclado (Tab, Enter, Espacio, Esc) con foco visible.
- AccessibleContext: `Paracetamol 650 mg, 14:00, Pendiente`.
- Botones de altura amplia; texto escalable (Normal, Grande, Muy grande).

### 9. Cumplimiento JavaBean

- [x] Constructor público sin argumentos
- [x] Serializable
- [x] Getters/setters con convención get/set/is
- [x] Propiedades bound con PropertyChangeSupport

## 4. ANÁLISIS DE REQUISITOS

### 4.1. Identificación de usuarios y perfiles

| ID Perfil | Nombre del Perfil / Actor | Tipo | Descripción y Objetivos Principales | Nivel de Privilegios / Alcance |
| :--- | :--- | :--- | :--- | :--- |
| USR-01 | Usuario sin cuenta | Humano | No hay contenido público: solo puede registrarse o iniciar sesión. | Solo lectura en recursos públicos. |
| USR-02 | Usuario registrado | Humano | Opera sobre las funcionalidades principales de negocio, gestiona su perfil y consulta su historial. | Lectura y escritura limitada a sus propios recursos. |
| SYS-01 | Planificador de avisos | Sistema | Es quien dispara notificaciones y alarmas y marca las tomas como omitidas, que es lo que usa RF-08. | Acceso restringido a endpoints autenticados por clave/token. |
| USR-03 | Administrador del sistema | Humano | Gestiona el mantenimiento operativo de la plataforma, el catálogo maestro de centros médicos y la supervisión del servicio. | Acceso autenticado a configuración y catálogos maestros; sin acceso a datos médicos privados de los usuarios (RGPD). |

### 4.2. Requisitos funcionales

| ID | Módulo / Área | Descripción del Requisito Funcional | Perfil(es) | Criterio de Verificación |
| :--- | :--- | :--- | :--- | :--- |
| RF-01 | Acceso | El sistema permitirá el registro de nuevos usuarios mediante correo electrónico único y contraseña robusta. | USR-01 | Inserción efectiva en tabla usuarios con contraseña cifrada (bcrypt/Argon2id) y respuesta HTTP 201 Created (o HTTP 409 si el correo ya existe). |
| RF-02 | Acceso | El sistema permitirá iniciar y cerrar sesión validando credenciales y manteniendo el estado de forma segura. | USR-01, USR-02, USR-03 | Emisión de sesión/token válido con respuesta HTTP 200 OK tras credenciales correctas (HTTP 401 si fallan) y revocación efectiva en servidor/BD al cerrar sesión (HTTP 200/204). |
| RF-03 | Citas Médicas | El sistema permitirá programar recordatorios de citas médicas con fecha, hora y notificación asociada. | USR-02, SYS-01 | Registro persistido en tabla cita con respuesta HTTP 201 Created y disparo automático de notificación en la fecha/hora configuradas. |
| RF-04 | Accesibilidad | El sistema permitirá modificar dinámicamente el tamaño de fuente global de la interfaz de usuario. | USR-02 | Persistencia de la preferencia de escala en perfil/almacenamiento con respuesta HTTP 200 OK (o estado local) y reescalado efectivo de todos los textos sin solapamientos ni pérdida de legibilidad. |
| RF-05 | Medicación (Core) | El sistema permitirá registrar tratamientos farmacológicos indicando nombre, dosis, intervalo horario recurrente y primera toma. | USR-02 | Persistencia en tabla medicamento y generación automática de los registros de toma en registro_toma con respuesta HTTP 201 Created. |
| RF-06 | Medicación (Core) | El sistema permitirá eliminar medicamentos activos previa confirmación del usuario, cancelando sus alertas futuras. | USR-02 | Eliminación o baja del registro activo en medicamentos y cancelación de sus tomas pendientes en BD con respuesta HTTP 200 OK / 204 No Content, sin emisión de alertas posteriores. |
| RF-07 | Perfil y Cuenta | El sistema permitirá al usuario eliminar definitivamente su cuenta y datos médicos previa verificación de su contraseña actual. | USR-02 | Borrado físico en cascada de registros personales y médicos en BD (usuarios, medicamentos, citas_medicas, tomas_programadas), revocación de sesión y respuesta HTTP 200 OK / 204 No Content con redirección al inicio. |
| RF-08 | Adherencia | El sistema permitirá confirmar la toma de cada dosis programada y marcará automáticamente como

### 4.3. Requisitos no funcionales

| ID | Categoría | Descripción del Requisito No Funcional | Métrica / Umbral Objetivo | Método de Comprobación |
| :--- | :--- | :--- | :--- | :--- |
| RNF-01 | Rendimiento | Tiempo de respuesta de los endpoints críticos de la API bajo carga normal. | 300ms (percentil 95). | Pruebas con Postman / k6 / DevTools… |
| RNF-02 | Seguridad | Todas las comunicaciones entre cliente y servidor viajarán cifradas y las contraseñas nunca se almacenarán en texto plano. | HTTPS/TLS 1.2+ obligatorio; hash bcrypt o Argon2… | Auditoría de cabeceras y revisión de BD. |
| RNF-03 | Usabilidad y Accesibilidad | La interfaz será responsive y cumplirá las pautas de accesibilidad web (en coherencia con el módulo 0615). | Conformidad WCAG 2.1 nivel AA; Lighthouse 90. | Auditoría WAVE / Chrome Lighthouse. |
| RNF-04 | Compatibilidad | Funcionamiento consistente en las últimas versiones estables de los navegadores principales. | Chrome, Firefox, Edge y Safari (móvil/escritorio). | Matriz de pruebas cross-browser. |
| RNF-05 | Mantenibilidad | Código modular, documentado y sujeto a control de versiones con revisión por pares. | 100 % de cambios vía Pull Request aprobado. | Historial de GitHub y linters. |

### 4.4. Reglas de negocio

| ID | Regla de Negocio | Descripción | RF Asociado |
| :--- | :--- | :--- | :--- |
| RN-01 | Unicidad de cuenta | No pueden existir dos cuentas activas con la misma dirección de correo electrónico. | RF-01 |
| RN-02 | Validación temporal de citas | No se permitirá guardar recordatorios de citas con fechas pasadas ni con el campo de fecha vacío. | RF-03 |
| RN-03 | Integridad de pauta horaria | Todo medicamento registrado debe tener un nombre no vacío y un intervalo horario estrictamente mayor que cero (> 0). | RF-05 |
| RN-04 | Cancelación de alarmas al eliminar | La eliminación confirmada de un medicamento anulará de forma inmediata todas sus notificaciones pendientes; si se cancela la acción, se mantendrán intactas. | RF-06 |
| RN-05 | Re Autenticación y borrado físico | La baja de cuenta exigirá validar la contraseña actual del usuario e implicará el borrado físico definitivo de todos sus datos personales y médicos. | RF-07 |
| RN-06 | Umbral de dosis omitida | Toda toma programada que no sea confirmada dentro del margen de tiempo establecido pasará automáticamente a estado "Omitida" sin alterar el historial previo. | RF-08 |

### 4.5. Casos de uso o historias de usuario

#### HU-01 — Recordatorio de cita y ajuste de tamaño de letra
* **Descripción:** Como persona mayor con problemas de vista, quiero recordar una cita y cambiar el tamaño de letra para no forzar la visión.
* **Criterios de Aceptación:**
  * **Escenario 1 (Camino feliz):** Dado que el usuario ha iniciado sesión en la aplicación, cuando accede a los ajustes de visualización y selecciona un tamaño de fuente mayor o configura un recordatorio para su cita médica, entonces la interfaz aumenta el tamaño de todos los textos y programa una notificación de aviso para la fecha y hora indicadas.
  * **Escenario 2 (Error / Borde):** Dado que el usuario está configurando un recordatorio de cita, cuando intenta guardar la cita introduciendo una fecha pasada o dejando el campo de fecha vacío, entonces el sistema muestra un mensaje de error controlado ("Por favor, introduce una fecha válida y futura") y mantiene los datos previos sin guardar el registro incorrecto.
* **Requisitos vinculados:** RF-02, RF-03, RF-04, RNF-03, RNF-04, RN-02

#### HU-02 — Añadir medicamento con frecuencia horaria
* **Descripción:** Como persona con enfermedad puntual, quiero añadir un medicamento para tomarme cada x horas.
* **Criterios de Aceptación:**
  * **Escenario 1 (Camino feliz):** Dado que el usuario se encuentra en la sección de "Mis medicamentos", cuando pulsa en añadir nuevo tratamiento e introduce el nombre del fármaco, la dosis y el intervalo de horas (por ejemplo, cada 8 horas), entonces el sistema guarda el medicamento y programa las alarmas periódicas correspondientes.
  * **Escenario 2 (Error / Borde):** Dado que el usuario está registrando un nuevo medicamento, cuando introduce un intervalo de horas inválido (como 0 o un número negativo) o deja el nombre en blanco, entonces el sistema bloquea el guardado, muestra un mensaje de error claro y conserva los campos ya rellenados para su corrección.
* **Requisitos vinculados:** RF-05, RNF-01, RNF-04, RN-03

#### HU-03 — Eliminar medicamento finalizado
* **Descripción:** Como persona ya curada, quiero borrar un medicamento para dejar limpio el espacio.
* **Criterios de Aceptación:**
  * **Escenario 1 (Camino feliz):** Dado que el usuario tiene un medicamento activo en su listado, cuando selecciona la opción de eliminar sobre dicho fármaco y confirma la acción en el cuadro de diálogo, entonces el medicamento desaparece de su lista activa y se cancelan sus futuros recordatorios.
  * **Escenario 2 (Error / Borde):** Dado que el usuario pulsa por error el botón de eliminar un medicamento, cuando aparece la ventana de confirmación y pulsa "Cancelar" (o se pierde la conexión durante el borrado), entonces el sistema aborta la operación, mantiene el medicamento intacto en el listado y preserva sus alarmas configuradas.
* **Requisitos vinculados:** RF-06, RNF-01, RN-04

#### HU-04 — Eliminación de cuenta y datos personales
* **Descripción:** Como persona que ya no usa la aplicación, quiero borrar mi cuenta para eliminar mis datos.
* **Criterios de Aceptación:**
  * **Escenario 1 (Camino feliz):** Dado que el usuario ha iniciado sesión y accede a la configuración de su perfil, cuando seleccione "Eliminar cuenta", introduce su contraseña actual para verificar su identidad y confirma el borrado definitivo, entonces el sistema elimina todos sus datos personales y médicos de la base de datos y cierra su sesión redirigiendo a la pantalla de inicio.
  * **Escenario 2 (Error / Borde):** Dado que el usuario intenta eliminar su cuenta desde los ajustes de perfil, cuando introduce una contraseña incorrecta para confirmar la acción, entonces el sistema deniega el borrado, muestra un mensaje de error de autenticación y mantiene la cuenta y todos sus datos intactos.
* **Requisitos vinculados:** RF-02, RF-07, RNF-02, RN-05
* **Notas:** Ver regla general de protección de datos. Legalidad de la aplicación para borrar los datos.

#### HU-05 — Control estricto de medicación crónica
* **Descripción:** Como paciente con enfermedad crónica, quiero llevar un control estricto de mi medicación para evitar complicaciones a largo plazo u olvidos.
* **Criterios de Aceptación:**
  * **Escenario 1 (Camino feliz):** Dado que el paciente tiene un tratamiento crónico configurado en la aplicación, cuando llega la hora de una toma y marca el medicamento como "Tomado" en la notificación o en su panel diario, entonces el sistema registra la adherencia con fecha y hora exactas y actualiza su historial de cumplimiento.
  * **Escenario 2 (Error / Borde):** Dado que el paciente tiene una toma programada, cuando no confirma la ingesta tras pasar el margen de tiempo establecido, entonces el sistema emite una alerta de dosis omitida, la marca en rojo en el registro diario y conserva el historial previo sin alteraciones.
* **Requisitos vinculados:** RF-08, RNF-01, RNF-03, RN-06

### 4.6. Priorización de requisitos

Se va a utilizar la matriz MOSCOW. Es una herramienta de priorización ampliamente utilizada en la gestión de proyectos y el desarrollo de productos. Su nombre proviene de las primeras letras de las categorías que la componen: Must Have (Obligatorio), Should Have (Debería tener), Could Have (Podría tener) y Won't Have (No tendrá). Cada una de estas categorías tiene un propósito específico en el proceso de toma de decisiones [43].

| ID Requisito / HU | Prioridad MoSCoW | Valor de Negocio (1-5) | Esfuerzo / Complejidad (1-5) | Sprint Objetivo | Justificación |
| :--- | :--- | :---: | :---: | :--- | :--- |
| **RF-01** *(Acceso - Registro)* | **Must** | 5 | 2 | Sprint 5 | Requisito habilitador indispensable para crear cuentas únicas (RN-01) y aislar datos médicos por usuario. |
| **RF-02 / HU-04** *(Acceso - Sesión)* | **Must** | 5 | 2 | Sprint 5 | Control de inicio y cierre de sesión seguro; necesario antes de habilitar cualquier funcionalidad privada. |
| **RF-05 / HU-02** *(Medicación Core - Alta)* | **Must** | 5 | 3 | Sprint 5 | Núcleo funcional (MVP) de Tempomedic: registro de fármacos, dosis y generación automática de alertas periódicas (RN-03). |
| **RF-08 / HU-05** *(Adherencia terapéutica)* | **Must** | 5 | 4 | Sprint 6 | Cierra el flujo principal de valor mediante confirmación de tomas y marcado automático como *"Omitida"* por SYS-01 (RN-06). |
| **RF-06 / HU-03** *(Medicación Core - Baja)* | **Should** | 4 | 2 | Sprint 6 | Permite eliminar tratamientos finalizados y anular alertas pendientes (RN-04), aportando alto valor operativo tras tener el alta activa. |
| **RF-03 / HU-01** *(Citas Médicas)* | **Should** | 4 | 3 | Sprint 6 | Complementa el seguimiento farmacológico con recordatorios de citas futuras (RN-02) reutilizando el motor de avisos. |
| **RF-07 / HU-04** *(Perfil y Baja RGPD)* | **Should** | 4 | 2 | Sprint 6 | Obligatorio para cumplimiento normativo RGPD (borrado físico definitivo previa reautenticación, RN-05) antes del cierre del producto. |
| **RF-04 / HU-01** *(Accesibilidad visual)* | **Could** | 3 | 2 | Sprint 7 | Mejora de accesibilidad (escalado dinámico de fuente) de gran utilidad para personas mayores, abordable tras estabilizar el MVP. |
| **Integración receta electrónica / SMS externos** | **Won't** | 2 | 5 | Fuera de alcance (v2.0) | Descartado en este ciclo académico para evitar *scope creep* y asegurar la entrega estable antes de la Formación Dual (22/02/2027). |

### 4.7. Matriz de trazabilidad de requisitos

| ID Req. | Tipo | ID HU / CU | Regla de Negocio | Componente / Módulo | Entidad BD / Endpoint | Caso de Prueba Previsto |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **RF-01** | Funcional | — *(Habilitador de acceso)* | RN-01 | AuthModule | `usuarios` / `POST /api/v1/auth/register` | CP-01 (Registro válido con correo único y rechazo por duplicado) |
| **RF-02** | Funcional | HU-01, HU-04 | — | AuthModule | `usuarios`, `sesiones` / `POST /api/v1/auth/login`, `POST /api/v1/auth/logout` | CP-02 (Inicio de sesión válido y revocación efectiva al cerrar sesión) |
| **RF-03** | Funcional | HU-01 | RN-02 | AppointmentsModule | `citas` / `POST /api/v1/citas` | CP-03 (Alta de cita futura con notificación y bloqueo de fecha pasada/vacía) |
| **RF-04** | Funcional | HU-01 | — | AccessibilityUI | Preferencias de usuario / `PATCH /api/v1/usuarios/preferencias` | CP-04 (Escalado dinámico de fuente sin solapamientos ni cortes) |
| **RF-05** | Funcional | HU-02 | RN-03 | MedicationModule | `medicamentos`, `alertas` / `POST /api/v1/medicamentos` | CP-05 (Registro de fármaco con alertas periódicas y bloqueo si intervalo ≤ 0) |
| **RF-06** | Funcional | HU-03 | RN-04 | MedicationModule | `medicamentos`, `alertas` / `DELETE /api/v1/medicamentos/{id}` | CP-06 (Baja confirmada con cancelación de alertas y conservación si se cancela) |
| **RF-07** | Funcional | HU-04 | RN-05 | ProfileModule | `usuarios` / `DELETE /api/v1/usuarios/me` | CP-07 (Reautenticación con contraseña, borrado físico en cascada y redirección) |
| **RF-08** | Funcional | HU-05 | RN-06 | AdherenceModule / Scheduler (`SYS-01`) | `tomas` / `PATCH /api/v1/tomas/{id}/confirmar` | CP-08 (Confirmación "Tomado" con marca de tiempo y marcado automático "Omitida") |
| **RNF-01** | No Funcional | HU-02, HU-03, HU-05 | — | API Backend / Scheduler | Endpoints críticos (`/api/v1/...`) | CP-REND-01 (Tiempo de respuesta ≤ 300 ms en percentil 95) |
| **RNF-02** | No Funcional | HU-04 | — | Security Middleware | `usuarios.password_hash` / HTTPS TLS 1.2+ | CP-SEG-01 (Verificación de hash bcrypt/Argon2 y cifrado en tránsito) |
| **RNF-03** | No Funcional | HU-01, HU-05 | — | Frontend UI | Interfaz global responsive | CP-ACC-01 (Auditoría WCAG 2.1 AA y Lighthouse ≥ 90) |
| **RNF-04** | No Funcional | HU-01, HU-02 | — | Frontend UI | Vistas web principales | CP-COMP-01 (Matriz cross-browser: Chrome, Firefox, Edge y Safari) |
| **RNF-05** | No Funcional | Todas | — | Repositorio Git / CI | `SantiagoGonzalez12/Tempomedic` | CP-MANT-01 (100 % de cambios vía Pull Request aprobada y linters) |

## 5. DISEÑO DE LA SOLUCIÓN

### 5.1. Visión general de la arquitectura

### 5.2. Arquitectura software

#### 5.2.1. Patrón arquitectónico utilizado

#### 5.2.2. Componentes y módulos

#### 5.2.3. Comunicación entre componentes

### 5.3. Diseño de la base de datos

#### 5.3.1. Modelo conceptual

#### 5.3.2. Modelo lógico

#### 5.3.3. Modelo físico

#### 5.3.4. Diccionario de datos

### 5.4. Diseño de la interfaz de usuario

#### 5.4.1. Principios de usabilidad y accesibilidad

#### 5.4.2. Mapa de navegación

#### 5.4.3. Wireframes o prototipos

#### 5.4.4. Diseño visual final

### 5.5. Diseño de seguridad

#### 5.5.1. Autenticación y autorización

#### 5.5.2. Protección de datos

#### 5.5.3. Gestión de errores y validaciones

### 5.6. Diseño de integraciones y s externas

## 6. DESARROLLO E IMPLEMENTACIÓN

### 6.1. Tecnologías, lenguajes y frameworks utilizados

### 6.6. Implementación de la interfaz de usuario


## REFERENCIAS

[1] Centro FP Superior Campus Cámara Comercio Sevilla, *Guía Didáctica AEE Sprint Review 02: Análisis del Contexto y Viabilidad (Ctulo II)*, Módulo 0492 Proyecto Intermodular, Sevilla, España, 2026.

[2] Comunidad de Madrid, "La Tarjeta Sanitaria Virtual alcanza cerca de 57 millones de accesos en 2025" *Nota de Prensa Institucional*, Madrid, España, 2025, <https://www.telemadrid.es/noticias/madrid/La-Tarjeta-Sanitaria-Virtual-supera-los-57-millones-de-accesos-en-Madrid-en-2025-0-2847015272--20251226071127.html>.

[3] Equipo Desarrollador Tempomedic, *Informe de Resultados de la Encuesta de Necesidades y Usabilidad en Salud Digital (66 Usuarios)*, Repositorio Oficial Tempomedic, `docs/requisitos/ResultadosEncuesta.cxv` <https://github.com/SantiagoGonzalez12/Tempomedic/blob/main/docs/requisitos/ResultadosEncuesta.csv>, 2026.

[4] Agencia Estatal Boletín Oficial del Estado, *BOE-A-2023-13221 Real Decreto 405/2023, de 29 de mayo, por el que se actualizan los títulos de la formación profesional del sistema educativo de Técnico Superior en Desarrollo de Aplicaciones Multiplataforma y Técnico Superior en Desarrollo de Aplicaciones Web, de la familia profesional Informática y Comunicaciones, y se fijan sus enseñanzas mínimas*, BOE núm. 132, pp. 79000–79096, 3 de junio de 2023 <https://www.boe.es/diario_boe/txt.php?id=BOE-A-2023-13221>.

[5] Organización Mundial de la Salud (OMS). Medicación Sin Daño. 2022 <https://www.who.int/es/initiatives/medication-without-harm>

[6] Servicio de Información sobre Discapacidad. Porcentaje de pacientes que incumplen el tratamiento. 2019

[7] Agencia Española de Protección de Datos (AEPD), "Guía de Privacidad desde el Diseño," Madrid, España, 2019. 21/10/2026. Disponible en: <https://www.aepd.es/guias/guia-privacidad-desde-diseno.pdf>

[8] FormDev Software GmbH, "FlatLaf - Flat Look and Feel for Java Swing," *Maven Central Repository*, 2024. 21/10/2026. Disponible en: <https://central.sonatype.com/artifact/com.formdev/flatlaf>

[9] K. Beck, *Extreme Programming Explained: Embrace Change*, 2nd ed. Boston, MA, USA: Addison-Wesley, 2004. 21/10/2026. Disponible en: <https://ptgmedia.pearsoncmg.com/images/9780321278654/samplepages/9780321278654.pdf>

[10] Asociación Española de Normalización (AENOR), "Requisitos de accesibilidad para productos y servicios TIC (Norma UNE-EN 301 549:2022)," Madrid, España, 2022. 21/10/2026. Disponible en: <https://www.une.org/encuentra-tu-norma/busca-tu-norma/norma?c=N0068037>

[11] Organización Mundial de la Salud (OMS), *Adherencia a los tratamientos a largo plazo: Pruebas para la acción*. Ginebra: Organización Mundial de la Salud, 2003. [En línea]. Disponible en: <https://iris.who.int/handle/10665/42704>

[12] Organización Mundial de la Salud (OMS), *Global strategy on digital health 2020-2025*. Geneva: World Health Organization, 2021. [En línea]. Disponible en: <https://iris.who.int/handle/10665/344249>

[13] E. Heller, *Psicología del color: Cómo actúan los colores sobre los sentimientos y la razón*. Barcelona: Editorial Gustavo Gili, 2008. [En línea]. Disponible en: <https://gustavogili.com/psicologia-del-color-libro.html>

[14] "Reglamento (UE) 2016/679 (RGPD)" Boe.es. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://www.boe.es/doue/2016/119/L00001-00088.pdf>

[15] “BOE-A-2018-16673 Ley Orgánica 3/2018, de 5 de diciembre, de Protección de Datos Personales y garantía de los derechos digitales”, Boe.es. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://www.boe.es/buscar/act.php?id=BOE-A-2018-16673>

[16] "Resumen EUR-Lex RGPD" Europa.eu. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://eur-lex.europa.eu/ES/legal-content/summary/general-data-protection-regulation-gdpr.html>

[17] “Normativa sobre datos personales”, Gob.es. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://www.hacienda.gob.es/es-ES/El%20Ministerio/Paginas/DPD/Normativa_PD.aspx>

[18] P. Álgidos, “Marco de seguridad, legalidad y accesibilidad riguroso”, Github.com. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://github.com/user-attachments/files/33927910/DAM_DAW_PI.Sprint02MarcoLegal.pdf>

[19] LICENSE at main · JFormDesigner/FlatLaf. Disponible en: <https://github.com/JFormDesigner/FlatLaf/blob/main/LICENSE>

[20] LICENSE.md at main · junit-team/junit-framework. Disponible en: <https://github.com/junit-team/junit-framework/blob/main/LICENSE.md>

[21] “BOE-A-2023-13221 Real Decreto 405/2023, de 29 de mayo, por el que se actualizan los títulos de la formación profesional del sistema educativo de Técnico Superior en Desarrollo de Aplicaciones Multiplataforma y Técnico Superior en Desarrollo de Aplicaciones Web, de la familia profesional Informática y Comunicaciones, y se fijan sus enseñanzas mínimas”, Boe.es. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://www.boe.es/diario_boe/txt.php?id=BOE-A-2023-13221>

[22] “Qué es la UNE EN 301549”, Accede Me. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://accedeme.com/blog/que-es-la-une-en-301549>

[23] "W3C Web Content Accessibility Guidelines (WCAG) 2.2" w3.org. Consultado: el 25 de octubre de 2026. [En línea]. Disponible en: <https://www.w3.org/TR/WCAG22/>

[24] "Los problemas de suministro de medicamentos, un desafío creciente que pude generar desconfianza hacia los profesionales". elglobal. Consultado: el 21 de octubre de 2026. [En línea]. Disponible en: <https://elglobalfarma.com/farmacia/los-problemas-de-suministro-de-medicamentos-un-desafio-creciente-que-puede-generar-desconfianza-hacia-los-profesionales/>

[25] "Prevenir los errores en la toma de medicamentos". quironsalud. Consultado: el 26 de octubre de 2026. [En línea]. Disponible en: <https://www.tucanaldesalud.com/es/tusaludaldia/articulos/prevenir-errores-toma-medicamentos>

[26] "DISPENSACIÓN, ADHERENCIA Y USO ADECUADO DEL TRATAMIENTO". ADHe+. Consultado: el 3 de noviembre de 2026. [En línea]. Disponible en: <https://www.sefac.org/sites/default/files/2017-11/Adherencia_0.pdf>

[27] "¿Cómo realizar un registro diario de medicamentos?". Aprende Intitute. Consultado: el 3 de noviembre de 2026. [En línea]. Disponible en: <https://aprende.com/blog/bienestar/cuidado-del-adulto-mayor/como-realizar-un-registro-diario-de-medicamentos/>

[28] "Mitigación de riesgos". IBM. [En línea]. Disponible en: [https://www.ibm.com/es-es/think/topics/risk-mitigation](https://www.ibm.com/es-es/think/topics/risk-mitigation)

[29] "Plan de contingencia". Ciberseguridad.com. [En línea]. Disponible en: [https://ciberseguridad.com/normativa/espana/medidas/plan-contingencia/](https://ciberseguridad.com/normativa/espana/medidas/plan-contingencia/)

[30] "Matriz de riesgos: qué es, ejemplos y cómo crearla fácil". Pirani. [En línea]. Disponible en: [https://www.piranirisk.com/es/blog/matriz-de-riesgos-que-es-ejemplos-y-como-crearla-facil](https://www.piranirisk.com/es/blog/matriz-de-riesgos-que-es-ejemplos-y-como-crearla-facil)

[31] "Cómo financiar el desarrollo de una app: 7 vías realistas". Appfyl. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://blog.appfyl.com/es/blog/how-to-fund-mobile-app-development/>

[32] "Precio/hora progamador ¿cuánto cobra un desarrollador de software?". Yeeply. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://yeeply.com/blog/partners/precio-hora-programador-cuanto-cobra-desarrollador-de-software/>

[33] "Calculadora de consumo: PC Gaming". Calculatuluz. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <[https://yeeply.com/blog/partners/precio-hora-programador-cuanto-cobra-desarrollador-de-software/](https://calculatuluz.es/calculadora-consumo-pc-gaming/)>

[34] "Cuánto cuesta de verdad: rangos del mercado IT en España 2026". Redenet IPM. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://redenet.es/blog/cuanto-cuesta-mantenimiento-informatico-empresas/>

[35] "Hosting y dominio por solo 1€". arsys. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://www.arsys.es/hosting/promo?itc=3KPDD554-1J1XUL-F00AA1H&gclsrc=aw.ds&&acp=315441843&avl=19220919363|hosting||&utm_campaign=SGE-ES-CLA-CLAX------Arsys&utm_source=google&utm_medium=cpc&gad_source=1&gad_campaignid=315441843&gbraid=0AAAAAD_tijxKK1oO0eDRSAUJPIA-e8t53&gclid=CjwKCAiAzKvXBhBAEiwABLl9Au-pVv8WKqdWnQ3Hv-hZYsdvEPRcB3XHUltY2txLf3Y4gRNZC4jwoRoCBzoQAvD_BwE>

[36] "¿Cuánto cuesta subir una app al Google Play?". dribba. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://dribba.com/blog/cuanto-cuesta-subir-una-app-al-google-play>

[37] "Recetas con microondas para ahorrar energía". Naturgy. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://www.naturgy.es/hogar/blog/cuanto_consume_un_ordenador#como-calcular-el-consumo-mensual-de-un-ordenador>

[38] "Cómo calcular consumo eléctrico de un aparato". Tecnocultivo. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://tecnocultivo.es/blog/como-calcular-consumo-electrico-de-un-aparato/>

[39] "Tafiras fibras ópticas". Digi. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://www.digimobil.es/fibra-optica/>

[40] "Mantenimiento de Código Personalizado". reddit. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://www.reddit.com/r/Odoo/comments/1i5p4qd/custom_code_maintenance/?tl=es-419>

[41] "¿Cuánto cuesta la ayuda a domicilio en Sevilla en 2026?". Salutte. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://salutteayudadomicilio.com/cuanto-cuesta-la-ayuda-a-domicilio-en-sevilla-en-2026/>

[42] "Lo que Cuesta Enfermarse". meskeia. Consultado: el 4 de noviembre de 2026. [En línea]. Disponible en: <https://meskeia.com/visualizador-coste-sanidad/>

[43] "Método MOSCOW". THIGA media. Consultado: el 18 de diciembre de 2026. [En línea]. Disponible en: <https://www.media.thiga.co/es/glosario/matriz-moscow-descarga> 
