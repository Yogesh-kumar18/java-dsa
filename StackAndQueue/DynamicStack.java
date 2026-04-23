public class DynamicStack extends CustomStack{
    
  public DynamicStack(){
        super();// will call CustomStack()
    }

    public DynamicStack(int size){
        super(size);// will call CustomStack(size)
    }

    @Override
    public boolean push(int item) {
        //this thing will take care of it being full
      if(this.isFull()){
        //double the array size
        int[] temp = new int[data.length*2];
        //copy all the previous items in new array
        for(int i = 0 ; i<data.length; i++){
            temp[i] = data[i];
        }
        data = temp;
      }
      //at this point we know array is not full hence we can insert item normally
      //insert item
      return super.push(item);
    }

    
}
