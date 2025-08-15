# 📅 Agenda PWA - Projeto Java + Spring Boot

## 🏗️ ESTRUTURA DO PROJETO

```
Projeto PWA Agenda/
├── 📄 README.md                                   # Este arquivo
├── 📁 backend/                                    # 🖥️ BACKEND JAVA
│   ├── 📄 pom.xml                                 # Dependências Maven
│   └── 📁 src/
│       ├── 📁 main/
│       │   ├── 📁 java/
│       │   │   └── 📁 com/
│       │   │       └── 📁 agenda/
│       │   │           ├── 📄 AgendaPwaApplication.java
│       │   │           ├── 📁 model/              # Modelos de dados
│       │   │           ├── 📁 repository/         # Acesso ao banco
│       │   │           ├── 📁 service/            # Lógica de negócio
│       │   │           ├── 📁 controller/         # API REST
│       │   │           └── 📁 config/             # Configurações
│       │   └── 📁 resources/
│       │       └── 📄 application.properties      # Configurações do app
│       └── 📁 test/                               # Testes unitários
├── 📁 frontend/                                   # 🌐 FRONTEND PWA
│   ├── 📄 index.html                              # Página principal
│   ├── 📄 manifest.json                           # Configuração PWA
│   ├── 📁 css/                                    # Estilos
│   ├── 📁 js/                                     # JavaScript
│   └── 📁 icons/                                  # Ícones PWA
└── 📁 docs/                                       # 📚 Documentação
    └── 📄 API.md                                  # Documentação da API
```

## 🚀 COMO EXECUTAR

### Pré-requisitos
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### Backend
```bash
cd backend
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
# Abrir index.html no navegador
# Ou usar um servidor local simples
python -m http.server 3000
```

## 🔧 CONFIGURAÇÃO

1. **Banco de Dados**: Configure o MySQL em `backend/src/main/resources/application.properties`
2. **Porta**: Backend roda na porta 8080 por padrão
3. **CORS**: Configurado para aceitar requisições do frontend

## 📱 FUNCIONALIDADES PWA

- ✅ Calendário interativo
- ✅ Lista de eventos
- ✅ CRUD de eventos
- ✅ Interface responsiva
- ✅ Instalação como app
- ✅ Funcionamento offline

## 🛠️ TECNOLOGIAS

- **Backend**: Java 17, Spring Boot 3.2, JPA/Hibernate, MySQL
- **Frontend**: HTML5, CSS3, JavaScript ES6+, PWA
- **Build**: Maven
- **Banco**: MySQL 8.0

## 📝 PRÓXIMOS PASSOS

1. Implementar modelo de dados (Evento)
2. Criar Repository e Service
3. Implementar Controller REST
4. Desenvolver frontend JavaScript
5. Configurar Service Worker
6. Testes e validação
