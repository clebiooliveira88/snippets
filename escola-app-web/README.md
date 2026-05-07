# 📚 Sistema Escolar - PWA (Progressive Web App)

Plataforma completa de gestão escolar que funciona como aplicativo nativo em celular, tablet e desktop.

## 🚀 Características

- ✅ **PWA Completo** - Instale como um app
- ✅ **Offline First** - Funciona sem internet
- ✅ **Responsivo** - Mobile, tablet e desktop
- ✅ **iOS & Android** - Suporte nativo
- ✅ **Fast** - Carregamento otimizado
- ✅ **Seguro** - HTTPS obrigatório

## 📋 Pré-requisitos

- Python 3.8+
- pip (gerenciador de pacotes Python)
- Git

## 🛠️ Instalação Local

### 1. Clonar o repositório
```bash
git clone https://github.com/seu-usuario/escola-app.git
cd escola-app-web
```

### 2. Criar ambiente virtual
```bash
# No Windows
python -m venv venv
venv\Scripts\activate

# No macOS/Linux
python -m venv venv
source venv/bin/activate
```

### 3. Instalar dependências
```bash
pip install -r requirements.txt
```

### 4. Executar localmente
```bash
python app.py
```

Acesse: `http://localhost:5000`

## 🌍 Deploy

### Render (Recomendado)

1. **Crie uma conta** em [render.com](https://render.com)
2. **Conecte seu GitHub**
3. **Crie um novo Web Service**
4. **Selecione o repositório** `escola-app-web`
5. **Configure**:
   - **Build Command**: `pip install -r requirements.txt`
   - **Start Command**: `gunicorn app:app`
   - **Environment**: Python
6. **Deploy!**

### Railway

1. **Crie uma conta** em [railway.app](https://railway.app)
2. **Conecte GitHub**
3. **Crie novo projeto**
4. **Deploy automático**

## 📁 Estrutura do Projeto

```
escola-app-web/
├── app.py                      # Aplicação Flask principal
├── requirements.txt            # Dependências Python
├── Procfile                    # Configuração deploy
├── README.md                   # Este arquivo
│
├── templates/
│   ├── base.html              # Template base com PWA
│   ├── index.html             # Página inicial
│   ├── dashboard.html         # Dashboard
│   ├── alunos.html            # Gerenciador de alunos
│   ├── professores.html       # Gerenciador de professores
│   ├── notas.html             # Sistema de notas
│   ├── relatorios.html        # Relatórios
│   ├── configuracoes.html     # Configurações
│   ├── 404.html               # Erro 404
│   └── 500.html               # Erro 500
│
├── static/
│   ├── manifest.json          # Configuração PWA
│   ├── service-worker.js      # Service Worker (offline)
│   ├── offline.html           # Página offline
│   │
│   ├── css/
│   │   ├── style.css          # Estilos principais
│   │   └── responsive.css     # Media queries
│   │
│   ├── icon-192.png           # Ícone 192x192
│   └── icon-512.png           # Ícone 512x512
```

## 🎯 Como Usar

### No Browser
1. Acesse `https://seu-site.herokuapp.com`
2. Clique em "Instalar App"
3. Pronto! App instalado na tela inicial

### No Android
1. Abra seu app nativo Android
2. O WebView carrega a PWA automaticamente
3. Funciona como app nativo

### No iOS
1. Abra no Safari
2. Toque em "Compartilhar"
3. Selecione "Adicionar à tela inicial"
4. Pronto!

## 🔧 Configuração PWA

### Manifest
O arquivo `static/manifest.json` define:
- Nome e descrição do app
- Ícones (192x192 e 512x512)
- Cor do tema (#2563eb azul)
- Modo standalone (tela cheia)

### Service Worker
O arquivo `static/service-worker.js` implementa:
- Cache inteligente (cache-first para assets)
- Network-first para APIs
- Offline fallback
- Update automático

## 📱 Ícones

Você precisa dos arquivos:
- `static/icon-192.png` (192x192 pixels)
- `static/icon-512.png` (512x512 pixels)

### Gerar Ícones
Use: [PWA Asset Generator](https://www.pwa-asset-generator.xyz)

```bash
# Ou via ImageMagick
convert logo.png -resize 192x192 static/icon-192.png
convert logo.png -resize 512x512 static/icon-512.png
```

## 🧪 Testando PWA

### Chrome DevTools
1. Abra DevTools: `F12`
2. Vá para: `Application` → `Manifest`
3. Verifique:
   - ✅ Manifest carregado
   - ✅ Ícones aparecem
   - ✅ Service Worker ativo

### Teste Offline
1. DevTools → `Network` → `Offline`
2. Recarregue
3. Deve mostrar página offline ou cache

## 🌐 HTTPS (Obrigatório)

PWA só funciona em HTTPS!

Render, Railway e Vercel fornecem HTTPS automaticamente.

Para verificar:
```bash
curl -I https://seu-site.onrender.com
# Deve retornar HTTP/2 200
```

## 📊 API Endpoints

- `GET /` - Página inicial
- `GET /dashboard` - Dashboard
- `GET /alunos` - Alunos
- `GET /professores` - Professores
- `GET /notas` - Notas
- `GET /relatorios` - Relatórios
- `GET /configuracoes` - Configurações
- `GET /api/status` - Status do servidor
- `GET /api/dados` - Dados de exemplo
- `GET /health` - Health check

## 🐛 Debug

### Ver logs PWA
```javascript
// No console do browser
debugPWA()
```

### Limpar cache
```javascript
caches.keys().then(names => {
  names.forEach(name => caches.delete(name))
})
```

### Forçar atualização Service Worker
```javascript
navigator.serviceWorker.getRegistrations().then(registrations => {
  registrations.forEach(reg => reg.unregister())
})
```

## 🔒 Segurança

- ✅ HTTPS obrigatório
- ✅ Content Security Policy
- ✅ XSS protection
- ✅ CSRF protection
- ✅ Secure headers

## 📈 Performance

- ⚡ Cache-first para assets
- ⚡ Network-first para APIs
- ⚡ Compressão automática
- ⚡ Lazy loading
- ⚡ Minificação de CSS/JS

## 🚀 Melhorias Futuras

- [ ] Autenticação e login
- [ ] Banco de dados
- [ ] Push notifications
- [ ] Sync de dados offline
- [ ] Dark mode
- [ ] Múltiplos idiomas
- [ ] Dashboard avançado
- [ ] Relatórios em PDF

## 📞 Suporte

- [PWA Basics - Google](https://web.dev/progressive-web-apps/)
- [Service Workers - MDN](https://developer.mozilla.org/docs/Web/API/Service_Worker_API)
- [Web App Manifest - W3C](https://www.w3.org/TR/appmanifest/)

## 📄 Licença

Apache License 2.0

## 👨‍💻 Autor

Sistema Escolar SaaS - 2026
Desenvolvido com ❤️ para educação

---

**Versão**: 1.0.0  
**Última atualização**: 2026-05-07  
**Status**: ✅ Pronto para produção
