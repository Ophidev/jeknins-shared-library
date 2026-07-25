def call(Map args = [:]) {

    def dockerHubUserName = args.dockerHubUserName ?: error("docker hub user name is required!")
    def dockerHubPassword = args.dockerHubPassword ?: error("docker hub password is required!")
    def imageName = args.imageName ?: error("image is required!")
    def tagName = args.tagName ?: "latest"

    echo "Pushing ${imageName}:${tagName} to ${dockerHubUserName}'s Docker Hub account..."

    sh "docker login -u ${dockerHubUserName} -p ${dockerHubPassword}"
    sh "docker tag ${imageName}:${tagName} docker.io/${dockerHubUserName}/${imageName}:${tagName}"
    sh "docker push docker.io/${dockerHubUserName}/${imageName}:${tagName}"

}