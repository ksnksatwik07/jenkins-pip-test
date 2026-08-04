# jenkins-pip-test



pipeline{
    agent{
        node{
            label: 'docker-agent-python'
        }
    }
    stages{
        stage(BUild){
            steps{
                echo "hello build"
            }
        }
        stage(Test){
            steps{
                echo "Test"
            }
        }
        stage(depoly){
            steps{
                echo "Depoly"
            }
        }
        
    }
}
