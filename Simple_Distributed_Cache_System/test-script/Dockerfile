FROM ubuntu:20.04

RUN sed -i 's/archive.ubuntu.com/mirrors.tuna.tsinghua.edu.cn/g' /etc/apt/sources.list

RUN apt-get update && \
    apt-get install -y jq curl && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY test-script/sdcs-test.sh /app/


RUN chmod +x /app/sdcs-test.sh

ENTRYPOINT ["/bin/bash", "-c", "sleep 10 && ./sdcs-test.sh 3 && tail -f /dev/null"]