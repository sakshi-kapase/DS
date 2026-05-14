import sys
import io

input_stream=io.TextIOWrapper(sys.stdin.buffer)
for line in input_stream:
	words=line.split()
	for word in words:
		print('%s\t%s'%(word,1))


#hadoop jar /usr/local/hadoop/share/hadoop/tools/lib/hadoop-streaming-2.9.0.jar -input /4026/name.txt 
#-output /4026/output -mapper 'python3 mapper.py' -reducer 'python3 reducer.py'