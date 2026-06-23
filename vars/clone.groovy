def call(String gitBranchName, String gitRepoUrl) {
    git branch: "${gitBranchName}", url: "${gitRepoUrl}"
}