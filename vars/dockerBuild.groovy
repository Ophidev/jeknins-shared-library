def call (Map args = [:]) {

    def imageName = args.imageName ?: error("Image name is required!")
    def tagName = args.tagName ?: "latest"
    def context = args.context ?: "."

    echo "Building Docker image : ${imageName}:${tagName}"

    sh "docker build -t ${imageName}:${tagName} ${context}"
    
}